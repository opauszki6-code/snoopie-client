package gg.snoopie.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public final class SnoopieMenuScreen extends Screen {
    private static BlockPos savedBase;

    public SnoopieMenuScreen() {
        super(Text.literal("Snoopie Client"));
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 150;
        int top = this.height / 2 - 105;

        addDrawableChild(ButtonWidget.builder(Text.literal("Mark Base Here"), button -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null) {
                savedBase = client.player.getBlockPos().toImmutable();
            }
        }).dimensions(left + 14, top + 166, 132, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Clear Marker"), button -> {
            savedBase = null;
        }).dimensions(left + 154, top + 166, 132, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int left = this.width / 2 - 150;
        int top = this.height / 2 - 105;

        context.fill(left, top, left + 300, top + 210, 0xEE11111B);
        context.fill(left, top, left + 300, top + 3, 0xFF9B65FF);
        context.drawText(this.textRenderer, "SNOOPIE CLIENT", left + 14, top + 14, 0xFFFFFFFF, false);
        context.drawText(this.textRenderer, "RIGHT SHIFT  |  CLOSE", left + 14, top + 34, 0xFFBBA6E8, false);

        context.drawText(this.textRenderer, "BASE FINDER  -  PERSONAL WAYPOINT", left + 14, top + 62, 0xFFD8C7FF, false);
        context.drawText(this.textRenderer, "Save your own base location in this world:", left + 14, top + 82, 0xFFE9E3F5, false);

        if (savedBase == null) {
            context.drawText(this.textRenderer, "Saved base: none", left + 14, top + 105, 0xFFFFD18A, false);
        } else {
            context.drawText(this.textRenderer,
                    "Saved base: X " + savedBase.getX() + "  Y " + savedBase.getY() + "  Z " + savedBase.getZ(),
                    left + 14, top + 105, 0xFF9FE6B0, false);
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null) {
                double distance = Math.sqrt(client.player.squaredDistanceTo(
                        savedBase.getX() + 0.5, savedBase.getY() + 0.5, savedBase.getZ() + 0.5));
                context.drawText(this.textRenderer,
                        String.format(java.util.Locale.ROOT, "Distance: %.1f blocks", distance),
                        left + 14, top + 125, 0xFFE9E3F5, false);
            }
        }

        context.drawText(this.textRenderer, "HUD: FPS / CPS / Keystrokes (planned)", left + 14, top + 145, 0xFFBBA6E8, false);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
