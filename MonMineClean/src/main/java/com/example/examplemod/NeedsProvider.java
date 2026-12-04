package com.example.examplemod;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class NeedsProvider implements ICapabilitySerializable<NBTBase> {
    @CapabilityInject(PlayerNeeds.class)
    public static final Capability<PlayerNeeds> NEEDS_CAP = null;

    private PlayerNeeds instance = NEEDS_CAP.getDefaultInstance();

    @Override
    public boolean hasCapability(@Nonnull Capability<?> capability, @Nullable EnumFacing facing) {
        return capability == NEEDS_CAP;
    }

    @Nullable
    @Override
    public <T> T getCapability(@Nonnull Capability<T> capability, @Nullable EnumFacing facing) {
        return capability == NEEDS_CAP ? NEEDS_CAP.cast(this.instance) : null;
    }

    @Override
    public NBTBase serializeNBT() {
        return NEEDS_CAP.getStorage().writeNBT(NEEDS_CAP, this.instance, null);
    }

    @Override
    public void deserializeNBT(NBTBase nbt) {
        NEEDS_CAP.getStorage().readNBT(NEEDS_CAP, this.instance, null, nbt);
    }
}
