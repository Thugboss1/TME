// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui;

import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiTreeElement;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiScrollElement;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiBorderedRect;

public class ModularGuiTest extends ModularGuiScreen
{
    public ModularGuiTest() {
        super(550, 300);
    }
    
    public void addElements(final GuiElementManager manager) {
        final GuiBorderedRect background;
        manager.add(background = new GuiBorderedRect().setFillColour(-13619152).addReloadCallback(guiRect -> {
            final GuiBorderedRect guiBorderedRect = guiRect.setPos(this.guiLeft(), this.guiTop()).setSize(this.xSize, this.ySize);
            return;
        }));
        final GuiScrollElement scrollElement = new GuiScrollElement().setRelPos(5, 5).setSize(this.xSize - 10, this.ySize - 10).setStandardScrollBehavior();
        background.addChild(scrollElement);
        scrollElement.applyBackgroundElement(new GuiBorderedRect().setColours(-4144960, -1));
        final GuiTreeElement tree = ((MGuiElementBase<GuiTreeElement>)new GuiTreeElement().setRelPos(10, 10)).setSize(150, 200);
        scrollElement.addElement(tree);
        tree.addBackgroundChild(new GuiBorderedRect().setRelPos(-1, -1).setSize(152, 202).setFillColour(-11513776).setBorderColour(-16777216));
        for (int i = 0; i < 10; ++i) {
            final GuiLabel rootLabel = new GuiLabel("Root Node " + i).setSize(140, 14).setRelPos(10, 0);
            rootLabel.setAlignment(GuiAlign.LEFT);
            final GuiTreeElement.TreeNode rootNode = tree.addRootNode(rootLabel);
            rootNode.addDefaultExtendButton(-10, 2, 10, 10);
            for (int j = 0; j < 4; ++j) {
                final GuiLabel Label = new GuiLabel("Sub " + i + ", Node " + j).setSize(140, 14).setRelPos(15, 0);
                Label.setAlignment(GuiAlign.LEFT);
                final GuiTreeElement.TreeNode subNode = rootNode.addSubNode(Label);
                subNode.addDefaultExtendButton(-10, 2, 10, 10);
                for (int k = 0; k < 4; ++k) {
                    final GuiButton subSubLabel = new GuiButton("Sub " + i + ", Node " + j + " - " + k).setSize(170, 14).setRelPos(15, 0);
                    subSubLabel.setAlignment(GuiAlign.LEFT);
                    subSubLabel.enableVanillaRender();
                    final GuiTreeElement.TreeNode subSubNode = subNode.addSubNode(subSubLabel);
                    subSubNode.addDefaultExtendButton(-10, 2, 10, 10);
                }
            }
        }
        scrollElement.addElement(new MGuiElementBase<MGuiElementBase>().setRelPos(0, 0).setSize(170, 220));
    }
    
    @Override
    public void reloadGui() {
        super.reloadGui();
    }
}
