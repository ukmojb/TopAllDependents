package com.wdcftgg.topalldependents.mods.rftools;

import com.wdcftgg.topalldependents.TopAllDependents;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

import java.util.List;

@Mod.EventBusSubscriber(modid = TopAllDependents.MODID, value = Side.CLIENT)
public final class ReceiverTooltip {
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void translate(ItemTooltipEvent event) {
        if (ReceiverText.RECEIVER.equals(event.getItemStack().getItem().getRegistryName())) {
            List<String> lines = event.getToolTip();
            for (int i = 1; i < lines.size(); i++) {
                ITextComponent translation = ReceiverText.translate(lines.get(i));
                if (translation != null) {
                    lines.set(i, translation.getFormattedText());
                }
            }
        }
    }
}
