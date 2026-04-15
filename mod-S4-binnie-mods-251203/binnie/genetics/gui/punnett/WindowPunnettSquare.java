// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.punnett;

import binnie.core.resource.ResourceType;
import binnie.core.Binnie;
import javax.annotation.Nullable;
import binnie.core.resource.BinnieResource;
import binnie.core.resource.IBinnieTexture;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.resource.stylesheet.IStyleSheet;
import binnie.core.gui.resource.stylesheet.StyleSheetManager;
import binnie.core.gui.CraftGUI;
import binnie.genetics.Genetics;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.minecraft.Window;

public class WindowPunnettSquare extends Window
{
    public WindowPunnettSquare(final EntityPlayer player, final IInventory inventory, final Side side) {
        super(245, 205, player, inventory, side);
    }
    
    public static Window create(final EntityPlayer player, final IInventory inventory, final Side side) {
        return new WindowPunnettSquare(player, inventory, side);
    }
    
    public String getModId() {
        return Genetics.instance.getModId();
    }
    
    public String getBackgroundTextureName() {
        return "Punnett";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        this.setTitle("Punnett Square");
        CraftGUI.RENDER.setStyleSheet(StyleSheetManager.getSheet("punnett"));
    }
    
    private static class GuiTexture implements IBinnieTexture
    {
        @SideOnly(Side.CLIENT)
        @Nullable
        private BinnieResource resource;
        
        @SideOnly(Side.CLIENT)
        @Override
        public BinnieResource getTexture() {
            if (this.resource == null) {
                this.resource = Binnie.RESOURCE.getPNG("binniecore", ResourceType.GUI, "punnett");
            }
            return this.resource;
        }
    }
}
