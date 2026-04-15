// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.item.Item;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ITickable;

public class TileTinyPotato extends TileSimpleInventory implements ITickable
{
    private static final String TAG_NAME = "name";
    public int jumpTicks;
    public String name;
    public int nextDoIt;
    
    public TileTinyPotato() {
        this.jumpTicks = 0;
        this.name = "";
        this.nextDoIt = 0;
    }
    
    public void interact(final EntityPlayer player, final EnumHand hand, final ItemStack stack, final EnumFacing side) {
        final int index = side.func_176745_a();
        if (index >= 0) {
            final ItemStack stackAt = this.getItemHandler().getStackInSlot(index);
            if (!stackAt.func_190926_b() && stack.func_190926_b()) {
                player.func_184611_a(hand, stackAt);
                this.getItemHandler().setStackInSlot(index, ItemStack.field_190927_a);
            }
            else if (!stack.func_190926_b()) {
                final ItemStack copy = stack.func_77979_a(1);
                if (stack.func_190926_b()) {
                    player.func_184611_a(hand, stackAt);
                }
                else if (!stackAt.func_190926_b()) {
                    ItemHandlerHelper.giveItemToPlayer(player, stackAt);
                }
                this.getItemHandler().setStackInSlot(index, copy);
            }
        }
        this.jump();
        if (!this.field_145850_b.field_72995_K) {
            if (this.name.toLowerCase().trim().endsWith("shia labeouf") && this.nextDoIt == 0) {
                this.nextDoIt = 40;
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, ModSounds.doit, SoundCategory.BLOCKS, 1.0f, 1.0f);
            }
            for (int i = 0; i < this.getSizeInventory(); ++i) {
                final ItemStack stackAt2 = this.getItemHandler().getStackInSlot(i);
                if (!stackAt2.func_190926_b() && stackAt2.func_77973_b() == Item.func_150898_a(ModBlocks.tinyPotato)) {
                    player.func_145747_a((ITextComponent)new TextComponentString("Don't talk to me or my son ever again."));
                    return;
                }
            }
            PlayerHelper.grantCriterion((EntityPlayerMP)player, new ResourceLocation("botania", "main/tiny_potato_pet"), "code_triggered");
        }
    }
    
    public void jump() {
        if (this.jumpTicks == 0) {
            this.jumpTicks = 20;
        }
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_73012_v.nextInt(100) == 0) {
            this.jump();
        }
        if (this.jumpTicks > 0) {
            --this.jumpTicks;
        }
        if (this.nextDoIt > 0) {
            --this.nextDoIt;
        }
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        super.writePacketNBT(cmp);
        cmp.func_74778_a("name", this.name);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        super.readPacketNBT(cmp);
        this.name = cmp.func_74779_i("name");
    }
    
    @Override
    public int getSizeInventory() {
        return 6;
    }
}
