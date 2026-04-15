// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiButton;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import java.util.LinkedList;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiScrollElement;

public class GuiTreeElement extends GuiScrollElement
{
    private LinkedList<TreeNode> rootElements;
    private int nodeSpacing;
    
    public GuiTreeElement() {
        this.rootElements = new LinkedList<TreeNode>();
        this.nodeSpacing = 1;
    }
    
    public GuiTreeElement(final int xPos, final int yPos) {
        super(xPos, yPos);
        this.rootElements = new LinkedList<TreeNode>();
        this.nodeSpacing = 1;
    }
    
    public GuiTreeElement(final int xPos, final int yPos, final int xSize, final int ySize) {
        super(xPos, yPos, xSize, ySize);
        this.rootElements = new LinkedList<TreeNode>();
        this.nodeSpacing = 1;
    }
    
    @Override
    public void addChildElements() {
        super.addChildElements();
        this.setAllowedScrollAxes(true, true);
        this.setStandardScrollBehavior();
        this.useAbsoluteElementSize(true);
        this.getVerticalScrollBar().setHidden(true);
        this.defaultInsets.bottom = this.maxYPos() - this.horizontalScrollBar.yPos();
    }
    
    public LinkedList<TreeNode> getRootElements() {
        return this.rootElements;
    }
    
    public GuiTreeElement setNodeSpacing(final int nodeSpacing) {
        this.nodeSpacing = nodeSpacing;
        return this;
    }
    
    public void updateTree() {
        this.rootElements.forEach(TreeNode::updateNode);
    }
    
    public TreeNode addRootNode(final MGuiElementBase element) {
        final TreeNode node = new TreeNode(element, this);
        this.rootElements.add(node);
        this.addElement(element);
        this.updateTree();
        return node;
    }
    
    public void removeRootNode(final TreeNode node) {
        if (this.rootElements.contains(node)) {
            this.rootElements.remove(node);
            this.removeElement(node.element);
        }
    }
    
    @Override
    public void updateScrollElement() {
        int lastPos = this.getInsetRect().y;
        for (final MGuiElementBase element : this.scrollingElements) {
            if (element.isEnabled()) {
                if (element == this.backgroundElement) {
                    continue;
                }
                element.setYPos(lastPos);
                lastPos += this.elementYSize(element) + this.listSpacing;
            }
        }
        super.updateScrollElement();
    }
    
    public static class TreeNode
    {
        public MGuiElementBase element;
        private GuiTreeElement guiElement;
        public LinkedList<TreeNode> branches;
        public boolean extended;
        
        public TreeNode(final MGuiElementBase element, final GuiTreeElement guiElement) {
            this.branches = new LinkedList<TreeNode>();
            this.extended = false;
            this.element = element;
            this.guiElement = guiElement;
            this.element.reportYSizeChange = true;
        }
        
        public boolean isExtended() {
            return this.extended;
        }
        
        public void setExtended(final boolean extended) {
            this.setExtended(extended, true);
        }
        
        public void setExtended(final boolean extended, final boolean updateTree) {
            this.extended = extended;
            this.updateNode();
            if (updateTree) {
                this.guiElement.updateTree();
            }
            this.element.ySizeChanged(this.element);
        }
        
        public TreeNode addSubNode(final MGuiElementBase element) {
            final TreeNode node = new TreeNode(element, this.guiElement);
            this.branches.add(node);
            this.element.addChild(element);
            this.updateNode();
            this.guiElement.updateTree();
            return node;
        }
        
        public void removeNode(final TreeNode node) {
            this.branches.remove(node);
            this.element.removeChild(node.element);
        }
        
        public void updateNode() {
            int yPos = this.element.maxYPos() + this.guiElement.nodeSpacing;
            for (final TreeNode node : this.branches) {
                final MGuiElementBase nodeElement = node.element;
                nodeElement.setEnabled(this.extended);
                nodeElement.setYPos(yPos);
                yPos = yPos + nodeElement.getEnclosingRect().height + this.guiElement.nodeSpacing;
            }
            this.branches.forEach(TreeNode::updateNode);
        }
        
        public GuiButton addDefaultExtendButton(final int xOffset, final int yOffset, final int xSize, final int ySize) {
            final GuiButton button = new GuiButton();
            button.setTrim(false).setInsets(0, 0, 0, 0);
            button.setDisplaySupplier(() -> this.extended ? "\u25bc" : "\u25b6");
            button.setTextColour(0);
            button.setListener(() -> this.setExtended(!this.extended));
            button.setSize(xSize, ySize).setRelPos(this.element, xOffset, yOffset);
            button.setEnabledCallback(() -> !this.branches.isEmpty());
            this.element.addChild(button);
            return button;
        }
    }
}
