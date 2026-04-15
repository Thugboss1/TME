// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.inventory;

import net.minecraft.entity.Entity;
import slimeknights.tconstruct.common.Sounds;
import slimeknights.tconstruct.TConstruct;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.tools.ToolCore;
import java.util.Set;
import slimeknights.tconstruct.tools.common.tileentity.TileToolStation;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerToolForge extends ContainerToolStation
{
    public ContainerToolForge(final InventoryPlayer playerInventory, final TileToolStation tile) {
        super(playerInventory, tile);
    }
    
    @Override
    protected Set<ToolCore> getBuildableTools() {
        return TinkerRegistry.getToolForgeCrafting();
    }
    
    @Override
    protected void playCraftSound(final EntityPlayer player) {
        Sounds.playSoundForAll((Entity)player, SoundEvents.field_187698_i, 0.9f, 0.95f + 0.2f * TConstruct.random.nextFloat());
    }
}
