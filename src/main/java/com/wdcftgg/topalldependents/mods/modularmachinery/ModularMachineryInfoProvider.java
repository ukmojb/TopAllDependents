package com.wdcftgg.topalldependents.mods.modularmachinery;

import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.distribution.ConstellationSkyHandler;
import hellfirepvp.astralsorcery.common.constellation.distribution.WorldSkyHandler;
import kport.modularmagic.common.tile.TileConstellationProvider;
import kport.modularmagic.common.tile.TileStarlightInput;
import kport.modularmagic.common.tile.TileStarlightOutput;
import mcjty.theoneprobe.Tools;
import mcjty.theoneprobe.api.IProbeHitData;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.IProbeInfoProvider;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.api.TextStyleClass;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

import java.util.List;

public class ModularMachineryInfoProvider implements IProbeInfoProvider {

    // MMCE 的 TileStarlightInput 在被动收集与接收星能时均使用此上限。
    private static final int STARLIGHT_CAPACITY = 10000;
    private static final int CONSTELLATIONS_PER_ROW = 4;

    @Override
    public String getID() {
        return "topalldependents.modularmachinery";
    }

    @Override
    public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
        Object tile = world.getTileEntity(data.getPos());

        if (tile instanceof TileStarlightInput) {
            addValue(probeInfo, "starlight", ((TileStarlightInput) tile).getStarlightStored() + "/" + STARLIGHT_CAPACITY);
        } else if (tile instanceof TileStarlightOutput) {
            TileStarlightOutput starlightOutput = (TileStarlightOutput) tile;
            addValue(probeInfo, "starlight", Float.toString(starlightOutput.getStarlightProduced()));
            addValue(probeInfo, "constellation", ConstellationText.translate(starlightOutput.constellation));
        } else if (tile instanceof TileConstellationProvider) {
            ConstellationSkyHandler constellationSkyHandler = ConstellationSkyHandler.getInstance();
            WorldSkyHandler skyHandler = constellationSkyHandler == null
                    ? null
                    : constellationSkyHandler.getWorldHandler(world);
            List<IConstellation> constellations = skyHandler == null
                    ? null
                    : skyHandler.getActiveConstellations();
            IProbeInfo row = probeInfo.horizontal();
            row.text(Tools.text(TextStyleClass.LABEL, Tools.translate("top.magic.active_constellations"), ":"));
            IProbeInfo[] columns = new IProbeInfo[CONSTELLATIONS_PER_ROW];
            int count = 0;
            if (constellations != null) {
                for (IConstellation constellation : constellations) {
                    if (constellation == null) {
                        continue;
                    }
                    int column = count % CONSTELLATIONS_PER_ROW;
                    if (columns[column] == null) {
                        columns[column] = row.vertical();
                    }
                    columns[column].text(Tools.text(TextStyleClass.INFO, ConstellationText.translate(constellation)));
                    count++;
                }
            }
            if (count == 0) {
                row.text(Tools.text(TextStyleClass.INFO, Tools.translate("top.magic.none")));
            }
        }
    }

    private void addValue(IProbeInfo probeInfo, String key, Object value) {
        probeInfo.text(Tools.text(TextStyleClass.LABEL, Tools.translate("top.magic." + key),
                ": ", TextStyleClass.INFO, value));
    }
}
