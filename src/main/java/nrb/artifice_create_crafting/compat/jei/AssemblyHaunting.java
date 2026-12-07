package nrb.artifice_create_crafting.compat.jei;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllPartialModels;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory;
import com.simibubi.create.content.kinetics.fan.EncasedFanBlock;
import com.simibubi.create.content.kinetics.saw.SawBlock;
import com.simibubi.create.content.processing.sequenced.SequencedRecipe;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;

public class AssemblyHaunting extends SequencedAssemblySubCategory {
    private final AnimatedHauntingFan fan;

    public AssemblyHaunting() {
        super(25);
        fan = new AnimatedHauntingFan();
    }

    @Override
    public void draw(
            SequencedRecipe<?> recipe,
            GuiGraphics graphics,
            double mouseX,
            double mouseY,
            int index
    ) {
        PoseStack ms = graphics.pose();
        ms.pushPose();

        ms.translate(0, 51.5f, 0);
        ms.scale(.6f, .6f, .6f);

        fan.draw(graphics, getWidth() / 2, 30);

        ms.popPose();
    }

    public class AnimatedHauntingFan extends AnimatedKinetics {
        private static final float BASE_SCALE = 25f;
        private static final float CAMERA_DISTANCE = 20f;

        @Override
        public void draw(GuiGraphics graphics, int xOffset, int yOffset) {
            PoseStack ms = graphics.pose();
            ms.pushPose();

            ms.translate(xOffset, yOffset, 0);
            ms.translate(0, 0, 200);
            ms.translate(2, 22, 0);
            ms.mulPose(Axis.XP.rotationDegrees(-15.5f));
            ms.mulPose(Axis.YP.rotationDegrees(22.5f + 90));

            // Fan casing
            blockElement(AllBlocks.ENCASED_FAN.getDefaultState()
                    .setValue(EncasedFanBlock.FACING, Direction.UP))
                    .rotateBlock(0, 0, 90)
                    .atLocal(1, 0, 0)
                    .scale(getPerspectiveScale(1))
                    .render(graphics);

            // Propeller
            blockElement(AllPartialModels.ENCASED_FAN_INNER)
                    .rotateBlock(getCurrentAngle(), -270, 0)
                    .atLocal(1, 0, 0)
                    .scale(getPerspectiveScale(1))
                    .render(graphics);

            // Soul fire
            blockElement(Blocks.SOUL_FIRE.defaultBlockState())
                    .atLocal(-1, 0, 0)
                    .scale(getPerspectiveScale(-1))
                    .render(graphics);

            ms.popPose();
        }

        private float getPerspectiveScale(float x) {
            float rotationY = 22.5f + 90f;

            float z = -x * (float) Math.sin(Math.toRadians(rotationY));

            return BASE_SCALE * CAMERA_DISTANCE / (CAMERA_DISTANCE - z);
//            return BASE_SCALE;
        }
    }
}
