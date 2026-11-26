package com.wdcftgg.topalldependents.mods.modularmachinery;

import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import mcjty.theoneprobe.Tools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;

public final class ConstellationText {

    private ConstellationText() {
    }

    public static ITextComponent translate(IConstellation constellation) {
        if (constellation == null) {
            return Tools.translate("top.magic.none");
        }

        NBTTagCompound data = new NBTTagCompound();
        constellation.writeToNBT(data);
        String key = data.getString(IConstellation.getDefaultSaveKey());
        return Tools.translate(key);
    }
}
