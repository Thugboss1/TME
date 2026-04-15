// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.comp;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.tileentity.TileEntity;
import ic2.core.ref.BlockName;
import ic2.api.event.RetextureEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.Arrays;
import net.minecraft.nbt.NBTBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import ic2.core.item.tool.ItemObscurator;
import ic2.core.block.state.BlockStateUtil;
import ic2.core.util.Util;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import ic2.core.block.TileEntityBlock;

public class Obscuration extends TileEntityComponent
{
    private final Runnable changeHandler;
    private ObscurationData[] dataMap;
    
    public Obscuration(final TileEntityBlock parent, final Runnable changeHandler) {
        super(parent);
        this.changeHandler = changeHandler;
    }
    
    @Override
    public void readFromNbt(final NBTTagCompound nbt) {
        if (nbt.func_82582_d()) {
            return;
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            if (nbt.func_150297_b(facing.func_176610_l(), 10)) {
                final NBTTagCompound cNbt = nbt.func_74775_l(facing.func_176610_l());
                final Block block = Util.getBlock(cNbt.func_74779_i("block"));
                if (block != null) {
                    final String variant = cNbt.func_74779_i("variant");
                    final IBlockState state = BlockStateUtil.getState(block, variant);
                    if (state != null) {
                        final int rawSide = cNbt.func_74771_c("side");
                        if (rawSide >= 0) {
                            if (rawSide < EnumFacing.field_82609_l.length) {
                                final EnumFacing side = EnumFacing.field_82609_l[rawSide];
                                final int[] colorMultipliers = ItemObscurator.internColorMultipliers(cNbt.func_74759_k("colorMuls"));
                                final ObscurationData data = new ObscurationData(state, variant, side, colorMultipliers);
                                if (this.dataMap == null) {
                                    this.dataMap = new ObscurationData[EnumFacing.field_82609_l.length];
                                }
                                this.dataMap[facing.ordinal()] = data.intern();
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public NBTTagCompound writeToNbt() {
        if (this.dataMap == null) {
            return null;
        }
        final NBTTagCompound ret = new NBTTagCompound();
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final ObscurationData data = this.dataMap[facing.ordinal()];
            if (data != null) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74778_a("block", Util.getName(data.state.func_177230_c()).toString());
                nbt.func_74778_a("variant", data.variant);
                nbt.func_74774_a("side", (byte)data.side.ordinal());
                nbt.func_74783_a("colorMuls", data.colorMultipliers);
                ret.func_74782_a(facing.func_176610_l(), (NBTBase)nbt);
            }
        }
        return ret;
    }
    
    public boolean applyObscuration(final EnumFacing side, final ObscurationData data) {
        if (this.dataMap != null && data.equals(this.dataMap[side.ordinal()])) {
            return false;
        }
        if (this.dataMap == null) {
            this.dataMap = new ObscurationData[EnumFacing.field_82609_l.length];
        }
        this.dataMap[side.ordinal()] = data.intern();
        this.changeHandler.run();
        return true;
    }
    
    public void clear() {
        this.dataMap = null;
        this.changeHandler.run();
    }
    
    public boolean hasObscuration() {
        return this.dataMap != null;
    }
    
    public ObscurationData[] getRenderState() {
        if (this.dataMap == null) {
            return null;
        }
        return Arrays.copyOf(this.dataMap, this.dataMap.length);
    }
    
    public static class ObscurationComponentEventHandler
    {
        public static void init() {
            new ObscurationComponentEventHandler();
        }
        
        private ObscurationComponentEventHandler() {
            MinecraftForge.EVENT_BUS.register((Object)this);
        }
        
        @SubscribeEvent
        public void onObscuration(final RetextureEvent event) {
            if (event.state.func_177230_c() != BlockName.te.getInstance()) {
                return;
            }
            final TileEntity teRaw = event.getWorld().func_175625_s(event.pos);
            if (!(teRaw instanceof TileEntityBlock)) {
                return;
            }
            final Obscuration obscuration = ((TileEntityBlock)teRaw).getComponent(Obscuration.class);
            if (obscuration == null) {
                return;
            }
            final ObscurationData data = new ObscurationData(event.refState, event.refVariant, event.refSide, event.refColorMultipliers);
            if (obscuration.applyObscuration(event.side, data)) {
                event.setCanceled(event.applied = true);
            }
        }
    }
    
    public static class ObscurationData
    {
        public final IBlockState state;
        public final String variant;
        public final EnumFacing side;
        public final int[] colorMultipliers;
        
        public ObscurationData(final IBlockState state, final String variant, final EnumFacing side, final int[] colorMultipliers) {
            this.state = state;
            this.variant = variant;
            this.side = side;
            this.colorMultipliers = colorMultipliers;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ObscurationData)) {
                return false;
            }
            final ObscurationData o = (ObscurationData)obj;
            return o.state.equals(this.state) && o.variant.equals(this.variant) && o.side == this.side && Arrays.equals(o.colorMultipliers, this.colorMultipliers);
        }
        
        @Override
        public int hashCode() {
            return (this.state.hashCode() * 7 + this.side.ordinal()) * 23;
        }
        
        public ObscurationData intern() {
            return this;
        }
    }
}
