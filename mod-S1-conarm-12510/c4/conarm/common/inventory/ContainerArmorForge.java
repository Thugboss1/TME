// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.inventory;

import net.minecraft.entity.Entity;
import slimeknights.tconstruct.common.Sounds;
import slimeknights.tconstruct.TConstruct;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import c4.conarm.common.tileentities.TileArmorStation;
import c4.conarm.common.tileentities.TileArmorForge;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerArmorForge extends ContainerArmorStation
{
    public ContainerArmorForge(final InventoryPlayer playerInventory, final TileArmorForge tile) {
        super(playerInventory, tile, true);
    }
    
    @Override
    protected void playCraftSound(final EntityPlayer player) {
        Sounds.playSoundForAll((Entity)player, SoundEvents.field_187698_i, 0.9f, 0.95f + 0.2f * TConstruct.random.nextFloat());
    }
}
