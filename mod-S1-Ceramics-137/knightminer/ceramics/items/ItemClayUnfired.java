// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.items;

import java.util.Locale;
import knightminer.ceramics.library.Config;
import knightminer.ceramics.library.Util;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.item.Item;

public class ItemClayUnfired extends Item
{
    public ItemClayUnfired() {
        this.func_77637_a((CreativeTabs)Ceramics.tab);
        this.func_77627_a(true);
        this.setNoRepair();
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (final UnfiredType type : UnfiredType.values()) {
                if (type.shouldDisplay()) {
                    subItems.add((Object)new ItemStack((Item)this, 1, type.getMeta()));
                }
            }
        }
    }
    
    public int getItemStackLimit(final ItemStack stack) {
        return UnfiredType.fromMeta(stack.func_77952_i()).getStackSize();
    }
    
    public String func_77667_c(final ItemStack stack) {
        return "item." + Util.prefix("unfired." + UnfiredType.fromMeta(stack.func_77952_i()).getName());
    }
    
    public enum UnfiredType
    {
        BUCKET(16), 
        SHEARS(1), 
        BARREL, 
        BARREL_EXTENSION, 
        PORCELAIN, 
        PORCELAIN_BRICK, 
        FAUCET, 
        CHANNEL, 
        CLAY_PLATE_RAW, 
        CLAY_PLATE;
        
        private int meta;
        private int stackSize;
        
        private UnfiredType() {
            this.meta = this.ordinal();
            this.stackSize = 64;
        }
        
        private UnfiredType(final int stackSize) {
            this.meta = this.ordinal();
            this.stackSize = stackSize;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public boolean shouldDisplay() {
            switch (this) {
                case BUCKET: {
                    return Config.bucketEnabled && !Config.placeClayBucket;
                }
                case SHEARS: {
                    return Config.shearsEnabled;
                }
                case PORCELAIN:
                case PORCELAIN_BRICK: {
                    return Config.porcelainEnabled;
                }
                case BARREL:
                case BARREL_EXTENSION: {
                    return false;
                }
                case CLAY_PLATE:
                case CLAY_PLATE_RAW: {
                    return Config.armorEnabled;
                }
                case FAUCET:
                case CHANNEL: {
                    return Config.faucetEnabled;
                }
                default: {
                    return true;
                }
            }
        }
        
        public int getStackSize() {
            return this.stackSize;
        }
        
        public static UnfiredType fromMeta(int meta) {
            if (meta < 0 || meta >= values().length) {
                meta = 0;
            }
            return values()[meta];
        }
        
        public String getName() {
            return this.name().toLowerCase(Locale.US);
        }
        
        public String getTextureName() {
            String name = this.getName();
            if (!Config.porcelainEnabled && (this == UnfiredType.FAUCET || this == UnfiredType.CHANNEL)) {
                name += "_clay";
            }
            return name;
        }
    }
}
