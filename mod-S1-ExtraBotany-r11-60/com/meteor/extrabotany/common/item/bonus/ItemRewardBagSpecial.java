// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.bonus;

import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTBase;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemRewardBagSpecial extends ItemMod
{
    public static final String TAG_POOL = "exbot:pool";
    public static final ItemStack[] stacks;
    
    public ItemRewardBagSpecial() {
        super("specialbag");
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final NBTTagCompound nbt = player.getEntityData().func_74775_l("PlayerPersisted");
        if (!nbt.func_74764_b("exbot:pool")) {
            this.initPool(player);
        }
        if (nbt.func_74764_b("exbot:pool") && !world.field_72995_K) {
            final ItemStack reward = this.draw(player).func_77946_l();
            player.func_70099_a(reward, 0.0f).func_174868_q();
            stack.func_190918_g(1);
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.PLAYERS, 0.5f, 0.4f / (world.field_73012_v.nextFloat() * 0.4f + 0.8f));
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    private void initPool(final EntityPlayer player) {
        final NBTTagCompound nbt = player.getEntityData().func_74775_l("PlayerPersisted");
        NBTTagCompound nbt_ = new NBTTagCompound();
        final ItemStackHandler handler = new ItemStackHandler(100);
        final List<ItemStack> list = Arrays.asList(ItemRewardBagSpecial.stacks);
        Collections.shuffle(list, player.field_70170_p.field_73012_v);
        for (int i = 0; i < list.size(); ++i) {
            handler.setStackInSlot(i, (ItemStack)list.get(i));
        }
        nbt_ = handler.serializeNBT();
        nbt.func_74782_a("exbot:pool", (NBTBase)nbt_);
    }
    
    private ItemStack draw(final EntityPlayer player) {
        final NBTTagCompound nbt = player.getEntityData().func_74775_l("PlayerPersisted");
        final NBTTagCompound nbt_ = nbt.func_74775_l("exbot:pool");
        final ItemStackHandler handler = new ItemStackHandler();
        handler.deserializeNBT(nbt_);
        ItemStack stack = ItemStack.field_190927_a;
        int rnd = player.field_70170_p.field_73012_v.nextInt(handler.getSlots());
        int times = 0;
        boolean flag = false;
        while (stack.func_190926_b()) {
            if (++times > 100) {
                flag = true;
                break;
            }
            if (++rnd >= handler.getSlots()) {
                rnd = 0;
            }
            if (!handler.getStackInSlot(rnd).func_190926_b()) {
                stack = handler.getStackInSlot(rnd).func_77946_l();
                handler.setStackInSlot(rnd, ItemStack.field_190927_a);
                break;
            }
        }
        final NBTTagCompound newpool = handler.serializeNBT();
        nbt.func_74782_a("exbot:pool", (NBTBase)newpool);
        if (flag) {
            return new ItemStack(Items.field_151166_bC, 2);
        }
        return stack;
    }
    
    static {
        stacks = new ItemStack[] { new ItemStack(ModItems.silenteternity), new ItemStack(ModItems.lens, 1, 6), new ItemStack(ModItems.lens, 1, 6), new ItemStack(ModItems.lens, 1, 6), new ItemStack(ModItems.lens, 1, 6), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 3), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 4, 2), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag, 6, 1), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(ModItems.rewardbag943, 3), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4), new ItemStack(Items.field_151045_i, 4) };
    }
}
