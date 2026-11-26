package com.wdcftgg.topalldependents.mods.fluxnetworks;

import mcjty.theoneprobe.api.IBlockDisplayOverride;
import mcjty.theoneprobe.api.IProbeHitData;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.api.TextStyleClass;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import sonar.fluxnetworks.api.tiles.IFluxConnector;

public final class FluxControllerTitle implements IBlockDisplayOverride {
    private static final ResourceLocation CONTROLLER = new ResourceLocation("fluxnetworks", "fluxcontroller");

    @Override
    public boolean overrideStandardInfo(ProbeMode mode, IProbeInfo info, EntityPlayer player, World world, IBlockState state, IProbeHitData hit) {
        if (!CONTROLLER.equals(state.getBlock().getRegistryName())) {
            return false;
        }
        TileEntity tile = world.getTileEntity(hit.getPos());
        if (!(tile instanceof IFluxConnector) || !"Flux Controller".equals(((IFluxConnector) tile).getCustomName())) {
            return false;
        }
        ItemStack controller = new ItemStack(state.getBlock());
        info.horizontal().item(controller).vertical().itemLabel(controller).text(TextStyleClass.MODNAME + "Flux Networks");
        return true;
    }
}
