package org.novelocity.ccextra.mixin;

import dan200.computercraft.client.gui.ComputerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.novelocity.ccextra.Constants;

@Mixin(value = ComputerScreen.class, remap = false)
public class ComputerScreenMixin {
    @ModifyConstant(
            method = "renderBg(Lnet/minecraft/client/gui/GuiGraphics;FII)V",
            constant = @Constant(intValue = 38)
    )
    private int modifySidebarHeight(int original) {
        return Constants.GUISidebarScale;
    }
}
