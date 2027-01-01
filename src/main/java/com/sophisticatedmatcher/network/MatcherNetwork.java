//? if forge {
package com.sophisticatedmatcher.network;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.MatcherMenu;
import com.sophisticatedmatcher.util.MatcherData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.function.Supplier;

public final class MatcherNetwork {
    private static final String PROTOCOL_VERSION = "1";
    private static int messageId;
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(SophisticatedMatcherMod.MOD_ID, "main"),
            () -> PROTOCOL_VERSION, PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals);

    private MatcherNetwork() {
    }

    public static void init() {
        CHANNEL.registerMessage(messageId++, SaveRuleMessage.class, SaveRuleMessage::encode,
                SaveRuleMessage::decode, SaveRuleMessage::handle);
    }

    public static void sendSaveRule(int containerId, MatcherData.Rule rule) {
        CHANNEL.sendToServer(new SaveRuleMessage(containerId, MatcherData.encodeRule(rule)));
    }

    public record SaveRuleMessage(int containerId, CompoundTag rule) {
        private static void encode(SaveRuleMessage message, net.minecraft.network.FriendlyByteBuf buffer) {
            buffer.writeVarInt(message.containerId);
            buffer.writeNbt(message.rule);
        }

        private static SaveRuleMessage decode(net.minecraft.network.FriendlyByteBuf buffer) {
            int containerId = buffer.readVarInt();
            CompoundTag rule = buffer.readNbt();
            return new SaveRuleMessage(containerId, rule == null ? new CompoundTag() : rule);
        }

        private static void handle(SaveRuleMessage message, Supplier<NetworkEvent.Context> supplier) {
            NetworkEvent.Context context = supplier.get();
            ServerPlayer player = context.getSender();
            if (player != null) {
                context.enqueueWork(() -> {
                    if (player.containerMenu.containerId != message.containerId
                            || !(player.containerMenu instanceof MatcherMenu menu)) {
                        return;
                    }
                    ItemStack matcher = MatcherMenu.findMatcher(player);
                    MatcherData.Rule rule = MatcherData.decodeRule(message.rule);
                    if (matcher != null && MatcherData.saveRule(matcher, menu.previewStack(), rule)) {
                        player.getInventory().setChanged();
                    }
                });
            }
            context.setPacketHandled(true);
        }
    }
}
//?} elif <1.21.2 {
/*package com.sophisticatedmatcher.network;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.MatcherMenu;
import com.sophisticatedmatcher.util.MatcherData;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class MatcherNetwork {
    private MatcherNetwork() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(SaveRulePayload.TYPE, SaveRulePayload.STREAM_CODEC,
                MatcherNetwork::handleSaveRule);
    }

    public static void sendSaveRule(int containerId, MatcherData.Rule rule) {
        PacketDistributor.sendToServer(new SaveRulePayload(containerId, MatcherData.encodeRule(rule)));
    }

    private static void handleSaveRule(SaveRulePayload payload,
                                       net.neoforged.neoforge.network.handling.IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)
                || player.containerMenu.containerId != payload.containerId()
                || !(player.containerMenu instanceof MatcherMenu menu)) {
            return;
        }
        ItemStack matcher = MatcherMenu.findMatcher(player);
        MatcherData.Rule rule = MatcherData.decodeRule(payload.rule());
        if (matcher != null && MatcherData.saveRule(matcher, menu.previewStack(), rule)) {
            player.getInventory().setChanged();
        }
    }

    public record SaveRulePayload(int containerId, net.minecraft.nbt.CompoundTag rule)
            implements CustomPacketPayload {
        public static final Type<SaveRulePayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(
                SophisticatedMatcherMod.MOD_ID, "save_rule"));
        public static final StreamCodec<RegistryFriendlyByteBuf, SaveRulePayload> STREAM_CODEC = StreamCodec.of(
                SaveRulePayload::write, SaveRulePayload::read);

        private static void write(RegistryFriendlyByteBuf buffer, SaveRulePayload payload) {
            buffer.writeVarInt(payload.containerId());
            buffer.writeNbt(payload.rule());
        }

        private static SaveRulePayload read(RegistryFriendlyByteBuf buffer) {
            int containerId = buffer.readVarInt();
            net.minecraft.nbt.CompoundTag rule = buffer.readNbt();
            return new SaveRulePayload(containerId, rule == null ? new net.minecraft.nbt.CompoundTag() : rule);
        }

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }
}
*///?} elif <1.21.11 {
/*package com.sophisticatedmatcher.network;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.MatcherMenu;
import com.sophisticatedmatcher.util.MatcherData;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class MatcherNetwork {
    private MatcherNetwork() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(SaveRulePayload.TYPE, SaveRulePayload.STREAM_CODEC,
                MatcherNetwork::handleSaveRule);
    }

    public static void sendSaveRule(int containerId, MatcherData.Rule rule) {
        ClientPacketDistributor.sendToServer(new SaveRulePayload(containerId, MatcherData.encodeRule(rule)));
    }

    private static void handleSaveRule(SaveRulePayload payload,
                                       net.neoforged.neoforge.network.handling.IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)
                || player.containerMenu.containerId != payload.containerId()
                || !(player.containerMenu instanceof MatcherMenu menu)) {
            return;
        }
        ItemStack matcher = MatcherMenu.findMatcher(player);
        MatcherData.Rule rule = MatcherData.decodeRule(payload.rule());
        if (matcher != null && MatcherData.saveRule(matcher, menu.previewStack(), rule)) {
            player.getInventory().setChanged();
        }
    }

    public record SaveRulePayload(int containerId, net.minecraft.nbt.CompoundTag rule)
            implements CustomPacketPayload {
        public static final Type<SaveRulePayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(
                SophisticatedMatcherMod.MOD_ID, "save_rule"));
        public static final StreamCodec<RegistryFriendlyByteBuf, SaveRulePayload> STREAM_CODEC = StreamCodec.of(
                SaveRulePayload::write, SaveRulePayload::read);

        private static void write(RegistryFriendlyByteBuf buffer, SaveRulePayload payload) {
            buffer.writeVarInt(payload.containerId());
            buffer.writeNbt(payload.rule());
        }

        private static SaveRulePayload read(RegistryFriendlyByteBuf buffer) {
            int containerId = buffer.readVarInt();
            net.minecraft.nbt.CompoundTag rule = buffer.readNbt();
            return new SaveRulePayload(containerId, rule == null ? new net.minecraft.nbt.CompoundTag() : rule);
        }

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }
}
*///?} else {
/*package com.sophisticatedmatcher.network;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.MatcherMenu;
import com.sophisticatedmatcher.util.MatcherData;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class MatcherNetwork {
    private MatcherNetwork() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(SaveRulePayload.TYPE, SaveRulePayload.STREAM_CODEC,
                MatcherNetwork::handleSaveRule);
    }

    public static void sendSaveRule(int containerId, MatcherData.Rule rule) {
        ClientPacketDistributor.sendToServer(new SaveRulePayload(containerId, MatcherData.encodeRule(rule)));
    }

    private static void handleSaveRule(SaveRulePayload payload,
                                       net.neoforged.neoforge.network.handling.IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)
                || player.containerMenu.containerId != payload.containerId()
                || !(player.containerMenu instanceof MatcherMenu menu)) {
            return;
        }
        ItemStack matcher = MatcherMenu.findMatcher(player);
        MatcherData.Rule rule = MatcherData.decodeRule(payload.rule());
        if (matcher != null && MatcherData.saveRule(matcher, menu.previewStack(), rule)) {
            player.getInventory().setChanged();
        }
    }

    public record SaveRulePayload(int containerId, net.minecraft.nbt.CompoundTag rule)
            implements CustomPacketPayload {
        public static final Type<SaveRulePayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(
                SophisticatedMatcherMod.MOD_ID, "save_rule"));
        public static final StreamCodec<RegistryFriendlyByteBuf, SaveRulePayload> STREAM_CODEC = StreamCodec.of(
                SaveRulePayload::write, SaveRulePayload::read);

        private static void write(RegistryFriendlyByteBuf buffer, SaveRulePayload payload) {
            buffer.writeVarInt(payload.containerId());
            buffer.writeNbt(payload.rule());
        }

        private static SaveRulePayload read(RegistryFriendlyByteBuf buffer) {
            int containerId = buffer.readVarInt();
            net.minecraft.nbt.CompoundTag rule = buffer.readNbt();
            return new SaveRulePayload(containerId, rule == null ? new net.minecraft.nbt.CompoundTag() : rule);
        }

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }
}
*///?}
