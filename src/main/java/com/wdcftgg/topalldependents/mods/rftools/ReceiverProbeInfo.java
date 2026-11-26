package com.wdcftgg.topalldependents.mods.rftools;

import mcjty.theoneprobe.api.IProbeHitData;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.IProbeInfoProvider;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.apiimpl.ProbeInfo;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.World;

public final class ReceiverProbeInfo implements IProbeInfoProvider {
    private final IProbeInfoProvider original;

    public ReceiverProbeInfo(IProbeInfoProvider original) {
        this.original = original;
    }

    @Override
    public String getID() {
        return original.getID();
    }

    @Override
    public void addProbeInfo(ProbeMode mode, IProbeInfo info, EntityPlayer player, World world, IBlockState state, IProbeHitData hit) {
        if (!ReceiverText.RECEIVER.equals(state.getBlock().getRegistryName())) {
            original.addProbeInfo(mode, info, player, world, state, hit);
            return;
        }
        ProbeInfo translated = new ProbeInfo() {
            @Override
            public IProbeInfo text(String line) {
                ITextComponent translation = ReceiverText.translate(line);
                return translation == null ? super.text(line) : super.text(translation);
            }
        };
        original.addProbeInfo(mode, translated, player, world, state, hit);
        translated.getElements().forEach(info::element);
    }
}
