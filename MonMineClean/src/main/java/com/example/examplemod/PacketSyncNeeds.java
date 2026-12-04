package com.example.examplemod;

import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketSyncNeeds implements IMessage {
    private float poutine, syrup, anxiety, fatigue;

    public PacketSyncNeeds() {}

    public PacketSyncNeeds(PlayerNeeds needs) {
        this.poutine = needs.getPoutine();
        this.syrup = needs.getMapleSyrup();
        this.anxiety = needs.getAnxiety();
        this.fatigue = needs.getFatigue();
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        poutine = buf.readFloat();
        syrup = buf.readFloat();
        anxiety = buf.readFloat();
        fatigue = buf.readFloat();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeFloat(poutine);
        buf.writeFloat(syrup);
        buf.writeFloat(anxiety);
        buf.writeFloat(fatigue);
    }

    public static class Handler implements IMessageHandler<PacketSyncNeeds, IMessage> {
        @Override
        public IMessage onMessage(PacketSyncNeeds msg, MessageContext ctx) {
            Minecraft.getMinecraft().addScheduledTask(() -> {
                if (Minecraft.getMinecraft().player != null) {
                    PlayerNeeds needs = Minecraft.getMinecraft().player.getCapability(NeedsProvider.NEEDS_CAP, null);
                    if (needs != null) {
                        needs.setPoutine(msg.poutine);
                        needs.setMapleSyrup(msg.syrup);
                        needs.setAnxiety(msg.anxiety);
                        needs.setFatigue(msg.fatigue);
                    }
                }
            });
            return null;
        }
    }
}
