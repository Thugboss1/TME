// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.client.gui.chest;

import cpw.mods.ironchest.common.tileentity.chest.TileEntityIronChest;
import cpw.mods.ironchest.common.gui.chest.ContainerIronChest;
import net.minecraft.inventory.Container;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.IInventory;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GUIChest extends GuiContainer
{
    private GUI type;
    
    private GUIChest(final GUI type, final IInventory player, final IInventory chest) {
        super(type.makeContainer(player, chest));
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
        DIAMOND(new ResourceLocation("ironchest", "textures/gui/diamond_container.png")), 
        DIRT(new ResourceLocation("ironchest", "textures/gui/dirt_container.png"));
        
        public final ResourceLocation location;
        
        private ResourceList(final ResourceLocation loc) {
            this.location = loc;
        }
    }
    
    public enum GUI
    {
        IRON(184, 202, ResourceList.IRON, IronChestType.IRON), 
        GOLD(184, 256, ResourceList.GOLD, IronChestType.GOLD), 
        DIAMOND(238, 256, ResourceList.DIAMOND, IronChestType.DIAMOND), 
        COPPER(184, 184, ResourceList.COPPER, IronChestType.COPPER), 
        SILVER(184, 238, ResourceList.SILVER, IronChestType.SILVER), 
        CRYSTAL(238, 256, ResourceList.DIAMOND, IronChestType.CRYSTAL), 
        OBSIDIAN(238, 256, ResourceList.DIAMOND, IronChestType.OBSIDIAN), 
        DIRTCHEST9000(184, 184, ResourceList.DIRT, IronChestType.DIRTCHEST9000);
        
        private int xSize;
        private int ySize;
        private ResourceList guiResourceList;
        private IronChestType mainType;
        
        private GUI(final int xSize, final int ySize, final ResourceList guiResourceList, final IronChestType mainType) {
            this.xSize = xSize;
            this.ySize = ySize;
            this.guiResourceList = guiResourceList;
            this.mainType = mainType;
        }
        
        protected Container makeContainer(final IInventory player, final IInventory chest) {
            return new ContainerIronChest(player, chest, this.mainType, this.xSize, this.ySize);
        }
        
        public static GUIChest buildGUI(final IronChestType type, final IInventory playerInventory, final TileEntityIronChest chestInventory) {
            return new GUIChest(values()[chestInventory.getType().ordinal()], playerInventory, (IInventory)chestInventory, null);
        }
    }
}
