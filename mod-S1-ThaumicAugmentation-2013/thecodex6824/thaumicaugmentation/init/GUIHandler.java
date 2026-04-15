// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.inventory.Container;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GUIHandler implements IGuiHandler
{
    public Container getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return ThaumicAugmentation.proxy.getServerGUIElement(ID, player, world, x, y, z);
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return ThaumicAugmentation.proxy.getClientGUIElement(ID, player, world, x, y, z);
    }
    
    public enum TAInventory
    {
        WARDED_CHEST(0), 
        ARCANE_TERRAFORMER(1), 
        AUTOCASTER(2);
        
        private int id;
        
        private TAInventory(final int id) {
            this.id = id;
        }
        
        public int getID() {
            return this.id;
        }
    }
}
