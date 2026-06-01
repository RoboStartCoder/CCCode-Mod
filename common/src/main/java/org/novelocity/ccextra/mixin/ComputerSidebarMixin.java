package org.novelocity.ccextra.mixin;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

import dan200.computercraft.client.gui.ClientComputerActions;
import dan200.computercraft.client.gui.widgets.ComputerSidebar;
import org.novelocity.ccextra.client.gui.GuiSprites;

import dan200.computercraft.client.gui.widgets.DynamicImageButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ComputerSidebar.class, remap = false)
public class ComputerSidebarMixin {
    @Inject(
            method = "addButtons(Ljava/util/function/BooleanSupplier;Ldan200/computercraft/client/gui/ClientComputerActions;Ljava/util/function/Consumer;II)V",
            at = @At("TAIL")
    )
    private static void onAddButtonsTail(
            BooleanSupplier isOn,
            ClientComputerActions actions,
            Consumer<AbstractWidget> add,
            int x,
            int y,
            CallbackInfo ci
    ) {
        y += 16;
        add.accept(new DynamicImageButton(
                x,
                y,
                12,
                12,
                GuiSprites.LINK::get,
                (b) -> {
                    System.out.println("Butt");
                },
                new DynamicImageButton.HintedMessage(
                        Component.translatable("gui.ccextra.tooltip.pair"),
                        Component.translatable("gui.ccextra.tooltip.pair.key")
                )
        ));
    }
}
