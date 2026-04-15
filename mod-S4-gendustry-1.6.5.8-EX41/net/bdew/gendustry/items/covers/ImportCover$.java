// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items.covers;

import scala.Function1;
import net.bdew.lib.capabilities.helpers.ItemHelper$;
import net.bdew.lib.capabilities.Capabilities$;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.bdew.lib.covers.ItemCover$class;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.covers.TileCoverable;
import net.bdew.lib.covers.ItemCover;
import net.bdew.lib.items.BaseItem;

public final class ImportCover$ extends BaseItem implements ItemCover
{
    public static final ImportCover$ MODULE$;
    
    static {
        new ImportCover$();
    }
    
    public boolean clickCover(final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayer player) {
        return ItemCover$class.clickCover((ItemCover)this, te, side, cover, player);
    }
    
    public boolean isEmittingSignal(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        return ItemCover$class.isEmittingSignal((ItemCover)this, te, side, cover);
    }
    
    public ItemStack onInstall(final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayerMP player) {
        return ItemCover$class.onInstall((ItemCover)this, te, side, cover, player);
    }
    
    public ItemStack onRemove(final ItemStack cover) {
        return ItemCover$class.onRemove((ItemCover)this, cover);
    }
    
    public ItemStack getDisplayItem(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        return ItemCover$class.getDisplayItem((ItemCover)this, te, side, cover);
    }
    
    public boolean isCoverTicking() {
        return true;
    }
    
    public boolean isValidTile(final TileCoverable te, final EnumFacing side, final ItemStack stack) {
        return ((TileEntity)te).hasCapability(Capabilities$.MODULE$.CAP_ITEM_HANDLER(), side);
    }
    
    public void tickCover(final TileCoverable te, final EnumFacing side, final ItemStack coverStack) {
        if (te.getWorldObject().func_82737_E() % 20L == 0L) {
            ItemHelper$.MODULE$.getItemHandler(te.getWorldObject(), ((TileEntity)te).func_174877_v().func_177972_a(side), side.func_176734_d()).foreach((Function1)new ImportCover$$anonfun$tickCover.ImportCover$$anonfun$tickCover$1(te, side));
        }
    }
    
    private ImportCover$() {
        super("import_cover");
        ItemCover$class.$init$((ItemCover)(MODULE$ = this));
    }
}
