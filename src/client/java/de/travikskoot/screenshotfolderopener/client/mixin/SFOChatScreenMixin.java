package de.travikskoot.screenshotfolderopener.client.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import de.travikskoot.screenshotfolderopener.client.util.SFOScreenshotRevealer;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.ActiveTextCollector;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.nio.file.Path;

@Mixin(ChatScreen.class)
public abstract class SFOChatScreenMixin extends Screen {

    @Shadow
    private ChatComponent.DisplayMode displayMode;

    protected SFOChatScreenMixin(Component title) {
        super(title);
    }

    @Inject(
        method = "mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private void screenshotfolderopener$openFolderOnRightClick(
        MouseButtonEvent event,
        boolean doubleClick,
        CallbackInfoReturnable<Boolean> cir
    ) {
        if (event.button() != InputConstants.MOUSE_BUTTON_RIGHT) {
            return;
        }

        ActiveTextCollector.ClickableStyleFinder finder =
            new ActiveTextCollector.ClickableStyleFinder(
                this.getFont(),
                (int) event.x(),
                (int) event.y()
            );

        //? if <26.2 {
        /*this.minecraft.gui.getChat().captureClickableText(
            finder,
            this.minecraft.getWindow().getGuiScaledHeight(),
            this.minecraft.gui.getGuiTicks(),
            this.displayMode
        );
        *///?} else {
        this.minecraft.gui.hud.getChat().captureClickableText(
            finder,
            this.minecraft.getWindow().getGuiScaledHeight(),
            this.minecraft.gui.hud.getGuiTicks(),
            this.displayMode
        );
        //?}

        Style style = finder.result();
        if (style == null || !(style.getClickEvent() instanceof ClickEvent.OpenFile openFile)) {
            return;
        }

        Path folder = this.minecraft.gameDirectory.toPath()
            .resolve(Screenshot.SCREENSHOT_DIR).toAbsolutePath().normalize();
        Path file = openFile.file().toPath().toAbsolutePath().normalize();

        if (!folder.equals(file.getParent())) {
            return;
        }

        SFOScreenshotRevealer.reveal(file, folder);
        cir.setReturnValue(true);
    }
}