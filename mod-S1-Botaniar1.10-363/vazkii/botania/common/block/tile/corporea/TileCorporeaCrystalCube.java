// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.corporea;

import net.minecraftforge.common.model.animation.CapabilityAnimation;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.api.corporea.CorporeaHelper;
import vazkii.botania.api.corporea.ICorporeaSpark;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ITickable;
import vazkii.botania.api.corporea.ICorporeaRequestor;

public class TileCorporeaCrystalCube extends TileCorporeaBase implements ICorporeaRequestor, ITickable
{
    private static final String TAG_REQUEST_TARGET = "requestTarget";
    private static final String TAG_ITEM_COUNT = "itemCount";
    private static final String TAG_LOCK = "lock";
    private ItemStack requestTarget;
    private int itemCount;
    private int ticks;
    private int compValue;
    public boolean locked;
    private final IAnimationStateMachine asm;
    
    public TileCorporeaCrystalCube() {
        this.requestTarget = ItemStack.field_190927_a;
        this.itemCount = 0;
        this.ticks = 0;
        this.compValue = 0;
        this.locked = false;
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            this.asm = ModelLoaderRegistry.loadASM(new ResourceLocation("botania", "asms/block/corporeacrystalcube.json"), ImmutableMap.of());
        }
        else {
            this.asm = null;
        }
    }
    
    public void func_73660_a() {
        ++this.ticks;
        if (this.ticks % 20 == 0) {
            this.updateCount();
        }
    }
    
    public void setRequestTarget(final ItemStack stack) {
        if (!stack.func_190926_b() && !this.locked) {
            final ItemStack copy = stack.func_77946_l();
            copy.func_190920_e(1);
            this.requestTarget = copy;
            this.updateCount();
            if (!this.field_145850_b.field_72995_K) {
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
            }
        }
    }
    
    public ItemStack getRequestTarget() {
        return this.requestTarget;
    }
    
    public int getItemCount() {
        return this.itemCount;
    }
    
    public void doRequest(final boolean fullStack) {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final ICorporeaSpark spark = this.getSpark();
        if (spark != null && spark.getMaster() != null && this.requestTarget != null) {
            final int count = fullStack ? this.requestTarget.func_77976_d() : 1;
            this.doCorporeaRequest(this.requestTarget, count, spark);
        }
    }
    
    private void updateCount() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final int oldCount = this.itemCount;
        this.itemCount = 0;
        final ICorporeaSpark spark = this.getSpark();
        if (spark != null && spark.getMaster() != null && this.requestTarget != null) {
            final List<ItemStack> stacks = CorporeaHelper.requestItem(this.requestTarget, -1, spark, true, false);
            for (final ItemStack stack : stacks) {
                this.itemCount += stack.func_190916_E();
            }
        }
        if (this.itemCount != oldCount) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
            this.onUpdateCount();
        }
    }
    
    private void onUpdateCount() {
        final int oldCompValue = this.compValue;
        this.compValue = CorporeaHelper.signalStrengthForRequestSize(this.itemCount);
        if (this.compValue != oldCompValue) {
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
        }
    }
    
    public void writePacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.writePacketNBT(par1nbtTagCompound);
        NBTTagCompound cmp = new NBTTagCompound();
        if (!this.requestTarget.func_190926_b()) {
            cmp = this.requestTarget.func_77955_b(cmp);
        }
        par1nbtTagCompound.func_74782_a("requestTarget", (NBTBase)cmp);
        par1nbtTagCompound.func_74768_a("itemCount", this.itemCount);
        par1nbtTagCompound.func_74757_a("lock", this.locked);
    }
    
    public void readPacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.readPacketNBT(par1nbtTagCompound);
        final NBTTagCompound cmp = par1nbtTagCompound.func_74775_l("requestTarget");
        this.requestTarget = new ItemStack(cmp);
        this.itemCount = par1nbtTagCompound.func_74762_e("itemCount");
        this.locked = par1nbtTagCompound.func_74767_n("lock");
    }
    
    public int getComparatorValue() {
        return this.compValue;
    }
    
    @Override
    public void doCorporeaRequest(final Object request, final int count, final ICorporeaSpark spark) {
        if (!(request instanceof ItemStack)) {
            return;
        }
        final List<ItemStack> stacks = CorporeaHelper.requestItem(request, count, spark, true, true);
        spark.onItemsRequested(stacks);
        boolean did = false;
        for (final ItemStack reqStack : stacks) {
            if (this.requestTarget != null) {
                final EntityItem item = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5, reqStack);
                this.field_145850_b.func_72838_d((Entity)item);
                this.itemCount -= reqStack.func_190916_E();
                did = true;
            }
        }
        if (did) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
            this.onUpdateCount();
        }
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> cap, final EnumFacing side) {
        return cap == CapabilityAnimation.ANIMATION_CAPABILITY || super.hasCapability(cap, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> cap, final EnumFacing side) {
        if (cap == CapabilityAnimation.ANIMATION_CAPABILITY) {
            return (T)CapabilityAnimation.ANIMATION_CAPABILITY.cast((Object)this.asm);
        }
        return super.getCapability(cap, side);
    }
}
