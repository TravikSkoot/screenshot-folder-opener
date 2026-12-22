package de.travikskoot.screenshotfolderopener.client.util;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.util.Optional;

public final class SFOScreenshotHover {
    public static final Component TEXT = Component.empty()
        .append(Component.translatable("screenshotfolderopener.hover.title")
            .withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD))
        .append("\n")
        .append(line("left"))
        .append("\n")
        .append(line("right"));

    private SFOScreenshotHover() {
    }

    public static Component decorate(Component message) {
        MutableComponent result = Component.empty();
        boolean[] foundScreenshot = {false};

        FormattedText.StyledContentConsumer<Void> consumer = (style, text) -> {
            boolean isFilePart = style.getClickEvent() instanceof ClickEvent.OpenFile;
            if (isFilePart) {
                foundScreenshot[0] = true;
            }

            Style newStyle = isFilePart
                ? style.withHoverEvent(new HoverEvent.ShowText(TEXT))
                : style;

            result.append(Component.literal(text).setStyle(newStyle));
            return Optional.empty();
        };

        //? if >=26.4 {
        message.visit(consumer, null, Style.EMPTY);
        //?} else {
        /*message.visit(consumer, Style.EMPTY);
        *///?}

        return foundScreenshot[0] ? result : message;
    }

    private static Component line(String side) {
        return Component.empty()
            .append(Component.translatable("screenshotfolderopener.hover." + side + ".key")
                .withStyle(ChatFormatting.YELLOW))
            .append(Component.literal(": ").withStyle(ChatFormatting.DARK_GRAY))
            .append(Component.translatable("screenshotfolderopener.hover." + side + ".action")
                .withStyle(ChatFormatting.GRAY));
    }
}
