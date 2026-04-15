// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.google.common.collect.ImmutableList;

public class TilePlacerScannerMiner extends TileAdvInteractor
{
    TileMine miner;
    TileScanner scanner;
    TileUse user;
    
    public TilePlacerScannerMiner() {
        this.miner = this.registerNBT("miner", new TileMine());
        this.scanner = this.registerNBT("scanner", new TileScanner());
        this.user = this.registerNBT("user", new TileUse());
    }
    
    public Iterable<XUTile> getComponents() {
        return (Iterable<XUTile>)ImmutableList.of((Object)this.miner, (Object)this.scanner, (Object)this.user);
    }
    
    @Override
    protected Iterable<ItemStack> getDropHandler() {
        return null;
    }
    
    @Override
    protected boolean operate() {
        this.setDataAdvInteract(this.user);
        this.setDataBase(this.scanner);
        this.setDataAdvInteract(this.miner);
        this.user.button.value = TileUse.Button.RIGHT_CLICK;
        this.user.mode.value = TileUse.Mode.PLACE_BLOCK;
        if (this.scanner.calcCurrentState()) {
            this.miner.operate();
        }
        else {
            this.user.operate();
        }
        return true;
    }
    
    private void setDataAdvInteract(final TileAdvInteractor tile) {
        this.setDataBase(tile);
        tile.frequency = this.frequency;
        tile.active = this.active;
    }
    
    private void setDataBase(final XUTile tile) {
        tile.func_145834_a(this.field_145850_b);
        tile.func_174878_a(this.field_174879_c);
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return null;
    }
}
