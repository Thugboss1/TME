// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.client.gui.shulker;

import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import cpw.mods.ironchest.common.gui.shulker.ContainerIronShulkerBox;
import net.minecraft.inventory.Container;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.IInventory;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GUIShulkerChest extends GuiContainer
{
    private GUI type;
    
    private GUIShulkerChest(final GUI type, final IInventory player, final IInventory shulker) {
        super(type.makeContainer(player, shulker));
        this.type = type;
        this.field_146999_f = type.xSize;
        this.field_147000_g = type.ySize;
        this.field_146291_p = false;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.type.guiResourceList.location);
        final int x = (this.field_146294_l - this.field_146999_f) / 2;
        final int y = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(x, y, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    public enum ResourceList
    {
        IRON(new ResourceLocation("ironchest", "textures/gui/iron_container.png")), 
        COPPER(new ResourceLocation("ironchest", "textures/gui/copper_container.png")), 
        SILVER(new ResourceLocation("ironchest", "textures/gui/silver_container.png")), 
        GOLD(new ResourceLocation("ironchest", "textures/gui/gold_container.png")), 
        DIAMOND(new ResourceLocation("ironchest", "textures/gui/diamond_container.png"));
        
        public final ResourceLocation location;
        
        private ResourceList(final ResourceLocation loc) {
            this.location = loc;
        }
    }
    
    public enum GUI
    {
        IRON(184, 202, ResourceList.IRON, IronShulkerBoxType.IRON), 
        GOLD(184, 256, ResourceList.GOLD, IronShulkerBoxType.GOLD), 
        DIAMOND(238, 256, ResourceList.DIAMOND, IronShulkerBoxType.DIAMOND), 
        COPPER(184, 184, ResourceList.COPPER, IronShulkerBoxType.COPPER), 
        SILVER(184, 238, ResourceList.SILVER, IronShulkerBoxType.SILVER), 
        CRYSTAL(238, 256, ResourceList.DIAMOND, IronShulkerBoxType.CRYSTAL), 
        OBSIDIAN(238, 256, ResourceList.DIAMOND, IronShulkerBoxType.OBSIDIAN);
        
        private int xSize;
        private int ySize;
        private ResourceList guiResourceList;
        private IronShulkerBoxType mainType;
        
        private GUI(final int xSize, final int ySize, final ResourceList guiResourceList, final IronShulkerBoxType mainType) {
            this.xSize = xSize;
            this.ySize = ySize;
            this.guiResourceList = guiResourceList;
            this.mainType = mainType;
        }
        
        protected Container makeContainer(final IInventory player, final IInventory shulker) {
            return new ContainerIronShulkerBox(player, shulker, this.mainType, this.xSize, this.ySize);
        }
        
        public static GUIShulkerChest buildGUI(final IronShulkerBoxType type, final IInventory playerInventory, final TileEntityIronShulkerBox shulkerInventory) {
            return new GUIShulkerChest(values()[shulkerInventory.getType().ordinal()], playerInventory, (IInventory)shulkerInventory, null);
        }
    }
}
