// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.mc;

import com.creativemd.creativecore.common.gui.opener.GuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.SubContainer;
import java.util.ArrayList;
import net.minecraft.inventory.Container;

public class ContainerSub extends Container
{
    public ArrayList<SubContainer> layers;
    @SideOnly(Side.CLIENT)
    public GuiContainerSub gui;
    public BlockPos coord;
    private boolean first;
    
    public ContainerSub(final EntityPlayer player, final SubContainer subContainer) {
        this.coord = null;
        this.first = true;
        this.layers = new ArrayList<SubContainer>();
        subContainer.container = this;
        this.layers.add(subContainer);
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
    
    public SubContainer getTopLayer() {
        return this.layers.get(this.layers.size() - 1);
    }
    
    public boolean isTopLayer(final SubContainer container) {
        return this.getTopLayer() == container;
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        for (int i = 0; i < this.layers.size(); ++i) {
            if (this.first) {
                this.layers.get(i).onOpened();
                this.first = false;
            }
            this.layers.get(i).onTick();
        }
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        for (int i = 0; i < this.layers.size(); ++i) {
            this.layers.get(i).onClosed();
        }
        GuiHandler.openContainers.remove(this);
    }
}
