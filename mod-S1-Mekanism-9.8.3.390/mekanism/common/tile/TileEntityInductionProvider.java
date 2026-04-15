// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.LangUtils;
import mekanism.common.tier.InductionProviderTier;
import mekanism.common.tile.prefab.TileEntityBasicBlock;

public class TileEntityInductionProvider extends TileEntityBasicBlock
{
    public InductionProviderTier tier;
    
    public TileEntityInductionProvider() {
        this.tier = InductionProviderTier.BASIC;
    }
    
    @Override
    public void onUpdate() {
    }
    
    public String getName() {
        return LangUtils.localize(this.func_145838_q().func_149739_a() + ".InductionProvider" + this.tier.getBaseTier().getSimpleName() + ".name");
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final InductionProviderTier prevTier = this.tier;
            this.tier = InductionProviderTier.values()[dataStream.readInt()];
            if (prevTier != this.tier) {
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.tier.ordinal());
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.tier = InductionProviderTier.values()[nbtTags.func_74762_e("tier")];
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        return nbtTags;
    }
}
