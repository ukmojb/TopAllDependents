package com.wdcftgg.topalldependents.mods.rftools;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;

import javax.annotation.Nullable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class ReceiverText {
    static final ResourceLocation RECEIVER = new ResourceLocation("rftools", "redstone_receiver_block");
    private static final Pattern OWNER = Pattern.compile("Owned by: (.+?) \\(channel (-?\\d+)\\)");

    private ReceiverText() {}

    @Nullable
    static ITextComponent translate(String line) {
        String plain = TextFormatting.getTextWithoutFormattingCodes(line);
        String key;
        Object[] args = {};
        if (plain.startsWith("Channel: ")) {
            key = "channel";
            args = new Object[]{plain.substring("Channel: ".length())};
        } else if (plain.startsWith("Owned by: ")) {
            Matcher owner = OWNER.matcher(plain);
            if (owner.matches()) {
                key = "owner_channel";
                args = new Object[]{owner.group(1), owner.group(2)};
            } else {
                key = "owner";
                args = new Object[]{plain.substring("Owned by: ".length())};
            }
        } else if (plain.startsWith("Output: ")) {
            key = "output";
            args = new Object[]{TextFormatting.WHITE + plain.substring("Output: ".length())};
        } else {
            switch (plain) {
                case "Analog mode: true": key = "analog_on"; break;
                case "Analog mode: false": key = "analog_off"; break;
                case "<Press Shift>": key = "shift"; break;
                case "No channel set! Right-click with another": key = "unpaired"; break;
                case "transmitter or receiver to pair": key = "pair"; break;
                case "This logic block sends redstone signals from": key = "help_signal"; break;
                case "a linked transmitter. Right click on a transmitter": key = "help_transmitter"; break;
                case "(or other receiver) to link": key = "help_receiver"; break;
                default: return null;
            }
        }
        ITextComponent component = new TextComponentTranslation("top.rftools.receiver." + key, args);
        if (line.startsWith(TextFormatting.GREEN.toString())) {
            component.getStyle().setColor(TextFormatting.GREEN);
        } else if (line.startsWith(TextFormatting.YELLOW.toString())) {
            component.getStyle().setColor(TextFormatting.YELLOW);
        } else if (line.startsWith(TextFormatting.WHITE.toString())) {
            component.getStyle().setColor(TextFormatting.WHITE);
        }
        return component;
    }
}
