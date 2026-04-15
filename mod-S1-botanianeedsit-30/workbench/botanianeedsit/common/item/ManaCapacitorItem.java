// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit.common.item;

import workbench.botanianeedsit.common.lexicon.LexiconIntegration;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.entity.item.EntityItem;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import workbench.botanianeedsit.client.ModelHandler;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.item.IManaDissolvable;
import net.minecraft.item.Item;

public class ManaCapacitorItem extends Item implements IManaDissolvable, ILexiconable, ModelHandler.IModelRegister
{
    private final int capacity;
    
    public ManaCapacitorItem(final int capacity) {
        this.func_77627_a(true);
        this.capacity = capacity;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
            items.add((Object)new ItemStack((Item)this, 1, 1));
        }
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return stack.func_77960_j() == 0;
    }
    
    public void onDissolveTick(final IManaPool pool, final ItemStack stack, final EntityItem item) {
        if (!item.field_70170_p.field_72995_K && !item.field_70128_L) {
            final boolean charged = stack.func_77960_j() == 0;
            if (pool.isOutputtingPower()) {
                if (!charged && pool.getCurrentMana() - this.capacity >= 0) {
                    this.processCharge(pool, stack, item, false);
                }
            }
            else if (charged && !pool.isFull()) {
                this.processCharge(pool, stack, item, true);
            }
        }
    }
    
    public void processCharge(final IManaPool pool, final ItemStack stack, final EntityItem item, final boolean charged) {
        pool.recieveMana(this.capacity * (charged ? 1 : -1));
        stack.func_190918_g(1);
        InventoryHelper.func_180173_a(item.field_70170_p, item.field_70165_t, item.field_70163_u, item.field_70161_v, new ItemStack((Item)this, 1, (int)(charged ? 1 : 0)));
    }
    
    public String func_77667_c(final ItemStack stack) {
        return (stack.func_77960_j() == 0) ? (super.func_77667_c(stack) + "_charged") : super.func_77667_c(stack);
    }
    
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(new ResourceLocation("botanianeedsit", this.getRegistryName().func_110623_a() + "_charged"), "inventory"));
        ModelLoader.setCustomModelResourceLocation((Item)this, 1, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconIntegration.capacitorEntry;
    }
}
