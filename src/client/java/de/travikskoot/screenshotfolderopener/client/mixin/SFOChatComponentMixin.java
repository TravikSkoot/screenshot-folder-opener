package de.travikskoot.screenshotfolderopener.client.mixin;

import de.travikskoot.screenshotfolderopener.client.util.SFOScreenshotHover;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChatComponent.class)
public class SFOChatComponentMixin {

    @ModifyVariable(
            method = "addMessage",
            at = @At("HEAD"),
            argsOnly = true
    )
    private Component sfo$addHoverText(Component message) {
        return SFOScreenshotHover.decorate(message);
    }
}