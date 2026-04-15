// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.entity;

import java.util.UUID;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.EnumAction;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.ForgeEventFactory;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.EnumHand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.WorldServer;
import net.minecraft.item.ItemStack;
import com.mojang.authlib.GameProfile;
import net.minecraftforge.common.util.FakePlayer;

public class FakePlayerCore extends FakePlayer
{
    private static GameProfile NAME;
    public boolean isSneaking;
    public ItemStack previousItem;
    public String myName;
    
    public FakePlayerCore(final WorldServer world) {
        super(world, FakePlayerCore.NAME);
        this.isSneaking = false;
        this.previousItem = ItemStack.field_190927_a;
        this.myName = "[CoFH]";
        this.field_71135_a = new NetServerHandlerFake(FMLCommonHandler.instance().getMinecraftServerInstance(), (EntityPlayerMP)this);
        this.field_70175_ag = false;
    }
    
    public static boolean isBlockBreakable(final FakePlayerCore player, final World worldObj, final BlockPos pos) {
        final IBlockState state = worldObj.func_180495_p(pos);
        if (state.func_177230_c().isAir(state, (IBlockAccess)worldObj, pos)) {
            return false;
        }
        if (player == null) {
            return state.func_185887_b(worldObj, pos) > -1.0f;
        }
        return state.func_185903_a((EntityPlayer)player, worldObj, pos) > -1.0f;
    }
    
    public void setItemInHand(final ItemStack m_item) {
        this.field_71071_by.field_70461_c = 0;
        this.field_71071_by.func_70299_a(0, m_item);
    }
    
    public void setItemInHand(final int slot) {
        this.field_71071_by.field_70461_c = slot;
    }
    
    public double func_70092_e(final double x, final double y, final double z) {
        return 0.0;
    }
    
    public double func_70011_f(final double x, final double y, final double z) {
        return 0.0;
    }
    
    public boolean func_70093_af() {
        return this.isSneaking;
    }
    
    public void func_70071_h_() {
        final ItemStack itemstack = this.previousItem;
        final ItemStack itemstack2 = this.func_184586_b(EnumHand.MAIN_HAND);
        if (!ItemStack.func_77989_b(itemstack2, itemstack)) {
            if (!itemstack.func_190926_b()) {
                this.func_110140_aT().func_111148_a(itemstack.func_111283_C(EntityEquipmentSlot.MAINHAND));
            }
            if (!itemstack2.func_190926_b()) {
                this.func_110140_aT().func_111147_b(itemstack2.func_111283_C(EntityEquipmentSlot.MAINHAND));
            }
            this.myName = "[CoFH]" + (itemstack2.func_190926_b() ? "" : (" using " + itemstack2.func_82833_r()));
        }
        this.previousItem = (itemstack2.func_190926_b() ? ItemStack.field_190927_a : itemstack2.func_77946_l());
        this.field_71134_c.func_73075_a();
    }
    
    public void tickItemInUse(final ItemStack updateItem) {
        if (!updateItem.func_190926_b() && ItemHelper.itemsEqualWithMetadata(this.previousItem, this.field_184627_bm)) {
            this.field_184628_bn = ForgeEventFactory.onItemUseTick((EntityLivingBase)this, this.field_184627_bm, this.field_184628_bn);
            if (this.field_184628_bn <= 0) {
                this.func_71036_o();
            }
            else {
                this.field_184627_bm.func_77973_b().onUsingTick(this.field_184627_bm, (EntityLivingBase)this, this.field_184628_bn);
                if (this.field_184628_bn <= 25 && this.field_184628_bn % 4 == 0) {
                    this.func_184584_a(updateItem, 5);
                }
                if (--this.field_184628_bn == 0 && !this.field_70170_p.field_72995_K) {
                    this.func_71036_o();
                }
            }
        }
        else {
            this.func_184602_cy();
        }
    }
    
    protected void func_184584_a(final ItemStack stack, final int par2) {
        if (stack.func_77975_n() == EnumAction.DRINK) {
            this.func_184185_a(SoundEvents.field_187664_bz, 0.5f, this.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f);
        }
        if (stack.func_77975_n() == EnumAction.EAT) {
            this.func_184185_a(SoundEvents.field_187537_bA, 0.5f + 0.5f * this.field_70146_Z.nextInt(2), (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.2f + 1.0f);
        }
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public float func_70047_e() {
        return this.getDefaultEyeHeight() + this.eyeHeight;
    }
    
    public float getDefaultEyeHeight() {
        return 1.1f;
    }
    
    static {
        FakePlayerCore.NAME = new GameProfile(UUID.fromString("5ae51d0b-e8bc-5a02-09f4-b5dbb05963da"), "[CoFH]");
    }
}
