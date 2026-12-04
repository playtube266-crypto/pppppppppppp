package com.example.examplemod;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;

public class NeedsStorage implements Capability.IStorage<PlayerNeeds> {
    @Nullable
    @Override
    public NBTBase writeNBT(Capability<PlayerNeeds> capability, PlayerNeeds instance, EnumFacing side) {
        NBTTagCompound tag = new NBTTagCompound();
        tag.setFloat("poutine", instance.getPoutine());
        tag.setFloat("syrup", instance.getMapleSyrup());
        tag.setFloat("anxiety", instance.getAnxiety());
        tag.setFloat("fatigue", instance.getFatigue());
        return tag;
    }

    @Override
    public void readNBT(Capability<PlayerNeeds> capability, PlayerNeeds instance, EnumFacing side, NBTBase nbt) {
        if (nbt instanceof NBTTagCompound) {
            NBTTagCompound tag = (NBTTagCompound) nbt;
            instance.setPoutine(tag.getFloat("poutine"));
            instance.setMapleSyrup(tag.getFloat("syrup"));
            instance.setAnxiety(tag.getFloat("anxiety"));
            instance.setFatigue(tag.getFloat("fatigue"));
        }
    }
}
