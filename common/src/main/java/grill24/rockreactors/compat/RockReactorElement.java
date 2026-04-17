package grill24.rockreactors.compat;

import grill24.rockreactors.RockReactors;
import grill24.rockreactors.data.FluidInteractionData;
import io.github.currenj.gelatinui.GelatinUi;
import io.github.currenj.gelatinui.gui.UI;
import io.github.currenj.gelatinui.gui.UIElement;
import io.github.currenj.gelatinui.gui.UIScreen;
import io.github.currenj.gelatinui.gui.components.*;
import io.github.currenj.gelatinui.gui.effects.WanderEffect;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public class RockReactorElement extends VBox {
    private UIScreen screen;

    public RockReactorElement(UIScreen screen, FluidInteractionData interactionData) {
        super();

        this.screen = screen;

        this.padding(5).spacing(3);

        // Get fluid item
        ItemStack fluidItem = interactionData.getFluidItemStackRepresentation();

        // Get condition item
        ItemStack conditionItem = interactionData.getCondition().getBlock()
            .map(block -> new ItemStack(block.asItem()))
            .orElse(ItemStack.EMPTY);

        // Get result item
        ItemStack resultItem = new ItemStack(interactionData.getResultBlock().asItem());

        // Create inputs HBox
        HBox interactionitems = UI.hbox().spacing(5).alignment(HBox.Alignment.CENTER);
        ItemRenderer<ItemRenderer.ItemRendererImpl> fluidRenderer = createItemRenderer(fluidItem);

        interactionitems.addChild(fluidRenderer);
        if (!conditionItem.isEmpty()) {
            ItemRenderer<ItemRenderer.ItemRendererImpl> conditionRenderer = createItemRenderer(conditionItem);
            interactionitems.addChild(conditionRenderer);
        }

        // Create arrow
        SpriteRectangle<SpriteRectangle.SpriteRectangleImpl> arrow = UI.spriteRectangle(16, 16,
                        Identifier.fromNamespaceAndPath(RockReactors.MOD_ID, "textures/arrow.png"));
        hoverScale(arrow, 1.5f);
        interactionitems.addChild(arrow);

        // Create output
        ItemRenderer<ItemRenderer.ItemRendererImpl> outputRenderer = UI.itemRenderer(resultItem);
        hoverScale(outputRenderer, 1.5f);
        String conditionName = interactionData.getCondition().getBlock()
                .map(block -> block.getName().getString())
                .orElse("block");
        outputRenderer.tooltip(screen, createResultTooltip(resultItem, interactionData.getConsumeChance(), conditionName));
        WanderEffect wanderEffect = new WanderEffect();
        wanderEffect.setRadius(2f);
        wanderEffect.setSpeed(1f);
        outputRenderer.addEffect(wanderEffect);
        interactionitems.addChild(outputRenderer);

        // Add to this VBox
        this.addChild(interactionitems);

//        this.backgroundSprite(SpriteData.texture(panelTex)
//                .uv(0, 0, 16, 16)
//                .tileScale(2f)
//                .slice(6, 6, 6, 6));
    }

    private <T extends UIElement<?>> T hoverScale(T element, float scale) {
        element.onMouseEnter(e -> element.setTargetScale(scale, true));
        element.onMouseExit(e -> element.setTargetScale(1.0f, true));
        return element;
    }

    private VBox createResultTooltip(ItemStack itemStack, float consumeChance, String conditionName) {
        final Identifier panelTex = Identifier.fromNamespaceAndPath(GelatinUi.MOD_ID, "textures/gui/panel.png");
        SpriteData panelSprite = SpriteData
                .texture(panelTex)
                .uv(0, 0, 15, 15)
                .textureSize(16, 16)
                .slice(11, 4, 7, 8)
                .tileScale(1f)
                .renderMode(SpriteRenderMode.TILE);

        VBox tooltipBox = UI.vbox().padding(5).spacing(2).backgroundSprite(panelSprite);
        tooltipBox.addChild(UI.spriteRectangle(16, 8, 0x00000000)
                .autoSize(true)
                .text(itemStack.getHoverName().getString(), UI.rgb(255, 255, 255)));

        if (consumeChance > 0f) {
            tooltipBox.addChild(UI.spriteRectangle(16, 8, 0x00000000)
                    .autoSize(true)
                    .text("Consumes " + conditionName + ": " + (consumeChance * 100 < 1f ? String.format("%.1f", consumeChance * 100) : Math.round(consumeChance * 100)) + "%", UI.rgb(255, 200, 50)));
        }

        return tooltipBox;
    }

    private SpriteRectangle.SpriteRectangleImpl createTooltip(ItemStack itemStack) {
        final Identifier panelTex = Identifier.fromNamespaceAndPath(GelatinUi.MOD_ID, "textures/gui/panel.png");
        SpriteRectangle.SpriteRectangleImpl tooltip = UI
                .spriteRectangle(16, 16, UI.rgb(0, 0, 0))
                .padding(5, 5)
                .autoSize(true).text(itemStack.getHoverName().getString(), UI.rgb(255, 255, 255))
                .texture(SpriteData
                        .texture(panelTex)
                        .uv(0, 0, 15, 15)
                        .textureSize(16, 16)
                        .slice(11, 4, 7, 8)
                        .tileScale(1f)
                        .renderMode(SpriteRenderMode.TILE)
                );
        return tooltip;
    }

    private ItemRenderer.ItemRendererImpl createItemRenderer(ItemStack itemStack) {
        ItemRenderer.ItemRendererImpl itemRenderer = UI.itemRenderer(itemStack);

        hoverScale(itemRenderer, 1.5f);
        SpriteRectangle.SpriteRectangleImpl tooltip = createTooltip(itemStack);
        itemRenderer.tooltip(screen, tooltip);

        return itemRenderer;
    }
}
