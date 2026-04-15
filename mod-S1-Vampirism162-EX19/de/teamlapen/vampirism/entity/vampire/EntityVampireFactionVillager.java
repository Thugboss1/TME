// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.vampire;

import java.util.Random;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.entity.IMerchant;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.core.ModItems;
import javax.annotation.Nonnull;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.core.ModVillages;
import javax.annotation.Nullable;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraft.entity.passive.EntityVillager;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;

public class EntityVampireFactionVillager extends EntityVampireFactionVillagerBase implements IVampire
{
    private static final EntityVillager.ITradeList[][] TRADES;
    
    public EntityVampireFactionVillager(final World worldIn) {
        super(worldIn);
    }
    
    @Nullable
    public IEntityLivingData func_180482_a(final DifficultyInstance difficulty, @Nullable final IEntityLivingData livingdata) {
        this.setProfession(ModVillages.profession_vampire_expert);
        return this.func_190672_a(difficulty, livingdata, false);
    }
    
    public boolean func_184645_a(final EntityPlayer player, final EnumHand hand) {
        if (player.func_184812_l_() || Helper.isVampire((Entity)player)) {
            return super.func_184645_a(player, hand);
        }
        if (player.field_70170_p.field_72995_K) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation(Helper.isHunter((Entity)player) ? "text.vampirism.vampire_villager.decline_trade_vampire" : "text.vampirism.vampire_villager.decline_trade_normal", new Object[0]), false);
        }
        return true;
    }
    
    public void func_70933_a(final MerchantRecipe recipe) {
        super.func_70933_a(recipe);
        final EntityPlayer player = this.func_70931_l_();
        if (player != null) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("text.vampirism.vampire_villager.trade_successful", new Object[0]), false);
        }
    }
    
    @Nonnull
    @Override
    protected EntityVillager.ITradeList[] getTrades(final int level) {
        if (level >= 2) {
            return (EntityVillager.ITradeList[])ArrayUtils.addAll((Object[])EntityVampireFactionVillager.TRADES[1], (Object[])EntityVampireFactionVillager.TRADES[2]);
        }
        return EntityVampireFactionVillager.TRADES[level];
    }
    
    static {
        TRADES = new EntityVillager.ITradeList[][] { { (EntityVillager.ITradeList)new ItemsForHeart(new EntityVillager.PriceInfo(10, 15), new ItemStack((Item)ModItems.pure_blood, 1, 0), new EntityVillager.PriceInfo(1, 1)), (EntityVillager.ITradeList)new ItemsForHeart(new EntityVillager.PriceInfo(25, 35), new ItemStack((Item)ModItems.pure_blood, 1, 1), new EntityVillager.PriceInfo(1, 1)), (EntityVillager.ITradeList)new ItemsForHeart(new EntityVillager.PriceInfo(30, 40), new ItemStack((Item)ModItems.pure_blood, 1, 2), new EntityVillager.PriceInfo(1, 1)), (EntityVillager.ITradeList)new ItemsForHeart(new EntityVillager.PriceInfo(1, 5), ModItems.item_coffin, new EntityVillager.PriceInfo(1, 1)) }, { (EntityVillager.ITradeList)new ItemsForHeart(new EntityVillager.PriceInfo(3, 12), new ItemStack((Item)ModItems.blood_bottle, 1, 9), new EntityVillager.PriceInfo(1, 15)), (EntityVillager.ITradeList)new ItemsForHeart(new EntityVillager.PriceInfo(30, 40), new ItemStack((Item)ModItems.pure_blood, 1, 4), new EntityVillager.PriceInfo(1, 1)), (EntityVillager.ITradeList)new ItemsForHeart(new EntityVillager.PriceInfo(20, 30), new ItemStack((Item)ModItems.pure_blood, 1, 3), new EntityVillager.PriceInfo(1, 1)) }, { (EntityVillager.ITradeList)new ItemsForHeart(new EntityVillager.PriceInfo(10, 30), new ItemStack[] { new ItemStack((Item)ModItems.vampire_cloak, 1, 0), new ItemStack((Item)ModItems.vampire_cloak, 1, 1), new ItemStack((Item)ModItems.vampire_cloak, 1, 2), new ItemStack((Item)ModItems.vampire_cloak, 1, 3), new ItemStack((Item)ModItems.vampire_cloak, 1, 4) }, new EntityVillager.PriceInfo(1, 1)) } };
    }
    
    private static class ItemsForHeart implements EntityVillager.ITradeList
    {
        private ItemStack[] sellingStacks;
        private EntityVillager.PriceInfo buying;
        private EntityVillager.PriceInfo selling;
        
        ItemsForHeart(final EntityVillager.PriceInfo price, final Item sell, final EntityVillager.PriceInfo amount) {
            this(price, new ItemStack[] { new ItemStack(sell) }, amount);
        }
        
        ItemsForHeart(final EntityVillager.PriceInfo price, final ItemStack sell, final EntityVillager.PriceInfo amount) {
            this(price, new ItemStack[] { sell }, amount);
        }
        
        ItemsForHeart(final EntityVillager.PriceInfo price, final ItemStack[] sellingStacks, final EntityVillager.PriceInfo amount) {
            this.sellingStacks = sellingStacks;
            this.buying = price;
            this.selling = amount;
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            final int price = this.buying.func_179412_a(random);
            final int count = this.selling.func_179412_a(random);
            final ItemStack selling = this.sellingStacks[random.nextInt(this.sellingStacks.length)].func_77946_l();
            selling.func_190920_e(count);
            final ItemStack first = new ItemStack((Item)ModItems.human_heart, price);
            ItemStack second = ItemStack.field_190927_a;
            if (price > 64) {
                second = new ItemStack((Item)ModItems.human_heart, price - 64);
                first.func_190920_e(price - second.func_190916_E());
            }
            recipeList.add((Object)new MerchantRecipe(first, second, selling));
        }
    }
}
