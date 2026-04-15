// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.research;

import net.minecraft.block.state.IBlockState;
import net.minecraftforge.oredict.OreDictionary;
import thaumcraft.api.internal.CommonInternals;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import java.util.concurrent.ConcurrentHashMap;

public class ScanOreDictionary implements IScanThing
{
    String research;
    String[] entries;
    public ConcurrentHashMap<Integer, Boolean> cache;
    
    public ScanOreDictionary(final String research, final String... entries) {
        this.cache = new ConcurrentHashMap<Integer, Boolean>();
        this.research = research;
        this.entries = entries;
    }
    
    @Override
    public boolean checkThing(final EntityPlayer player, final Object obj) {
        ItemStack stack = null;
        if (obj != null) {
            if (obj instanceof BlockPos) {
                final IBlockState state = player.field_70170_p.func_180495_p((BlockPos)obj);
                stack = state.func_177230_c().func_185473_a(player.field_70170_p, (BlockPos)obj, state);
            }
            else if (obj instanceof ItemStack) {
                stack = (ItemStack)obj;
            }
            else if (obj instanceof EntityItem && ((EntityItem)obj).func_92059_d() != null) {
                stack = ((EntityItem)obj).func_92059_d();
            }
        }
        if (stack != null && !stack.func_190926_b()) {
            final int hid = CommonInternals.generateUniqueItemstackId(stack);
            if (this.cache.containsKey(hid)) {
                return this.cache.get(hid);
            }
            final int[] ids = OreDictionary.getOreIDs(stack);
            for (final String entry : this.entries) {
                for (final int id : ids) {
                    if (OreDictionary.getOreName(id).equals(entry)) {
                        synchronized (this.cache) {
                            this.cache.put(hid, true);
                        }
                        return true;
                    }
                }
            }
            synchronized (this.cache) {
                this.cache.put(hid, false);
            }
        }
        return false;
    }
    
    @Override
    public String getResearchKey(final EntityPlayer player, final Object object) {
        return this.research;
    }
}
