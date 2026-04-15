// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.config.MekanismConfig;
import mekanism.common.base.IBoundingBlock;

public class TileEntityWindGenerator extends TileEntityGenerator implements IBoundingBlock
{
    private static final int[] SLOTS;
    public static final float SPEED = 32.0f;
    public static final float SPEED_SCALED = 8.0f;
    static final String[] methods;
    private double angle;
    private float currentMultiplier;
    private boolean isBlacklistDimension;
    
    public TileEntityWindGenerator() {
        super("wind", "WindGenerator", 200000.0, MekanismConfig.current().generators.windGenerationMax.val() * 2.0);
        this.isBlacklistDimension = false;
        this.inventory = NonNullList.func_191197_a(TileEntityWindGenerator.SLOTS.length, (Object)ItemStack.field_190927_a);
    }
    
    public void onLoad() {
        super.onLoad();
        this.isBlacklistDimension = MekanismConfig.current().generators.windGenerationDimBlacklist.val().contains(this.field_145850_b.field_73011_w.getDimension());
        if (this.isBlacklistDimension) {
            this.setActive(false);
        }
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.charge(0, (IStrictEnergyStorage)this);
            if (this.isBlacklistDimension) {
                return;
            }
            if (this.ticker % 20 == 0) {
                this.currentMultiplier = this.getMultiplier();
                this.setActive(this.currentMultiplier > 0.0f);
            }
            if (this.getActive()) {
                this.setEnergy(this.electricityStored + MekanismConfig.current().generators.windGenerationMin.val() * this.currentMultiplier);
            }
        }
        else if (this.getActive()) {
            this.angle = (this.angle + (this.func_174877_v().func_177956_o() + 4.0f) / 8.0f) % 360.0;
        }
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (this.field_145850_b.field_72995_K) {
            this.currentMultiplier = dataStream.readFloat();
            this.isBlacklistDimension = dataStream.readBoolean();
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.currentMultiplier);
        data.add((Object)this.isBlacklistDimension);
        return data;
    }
    
    public float getMultiplier() {
        if (this.field_145850_b.func_175678_i(this.func_174877_v().func_177982_a(0, 4, 0))) {
            final float minY = (float)MekanismConfig.current().generators.windGenerationMinY.val();
            final float maxY = (float)MekanismConfig.current().generators.windGenerationMaxY.val();
            final float minG = (float)MekanismConfig.current().generators.windGenerationMin.val();
            final float maxG = (float)MekanismConfig.current().generators.windGenerationMax.val();
            final float slope = (maxG - minG) / (maxY - minY);
            final float intercept = minG - slope * minY;
            final float clampedY = Math.min(maxY, Math.max(minY, (float)(this.func_174877_v().func_177956_o() + 4)));
            final float toGen = slope * clampedY + intercept;
            return toGen / minG;
        }
        return 0.0f;
    }
    
    public String[] getMethods() {
        return TileEntityWindGenerator.methods;
    }
    
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.electricityStored };
            }
            case 1: {
                return new Object[] { this.output };
            }
            case 2: {
                return new Object[] { this.BASE_MAX_ENERGY };
            }
            case 3: {
                return new Object[] { this.BASE_MAX_ENERGY - this.electricityStored };
            }
            case 4: {
                return new Object[] { this.getMultiplier() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Override
    public boolean canOperate() {
        return this.electricityStored < this.BASE_MAX_ENERGY && this.getMultiplier() > 0.0f && MekanismUtils.canFunction((TileEntity)this);
    }
    
    public void onPlace() {
        final Coord4D current = Coord4D.get((TileEntity)this);
        MekanismUtils.makeBoundingBlock(this.field_145850_b, this.func_174877_v().func_177967_a(EnumFacing.UP, 1), current);
        MekanismUtils.makeBoundingBlock(this.field_145850_b, this.func_174877_v().func_177967_a(EnumFacing.UP, 2), current);
        MekanismUtils.makeBoundingBlock(this.field_145850_b, this.func_174877_v().func_177967_a(EnumFacing.UP, 3), current);
        MekanismUtils.makeBoundingBlock(this.field_145850_b, this.func_174877_v().func_177967_a(EnumFacing.UP, 4), current);
        this.isBlacklistDimension = MekanismConfig.current().generators.windGenerationDimBlacklist.val().contains(this.field_145850_b.field_73011_w.getDimension());
    }
    
    public void onBreak() {
        this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, 1, 0));
        this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, 2, 0));
        this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, 3, 0));
        this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, 4, 0));
        this.field_145850_b.func_175698_g(this.func_174877_v());
    }
    
    @Override
    public boolean renderUpdate() {
        return false;
    }
    
    @Override
    public boolean lightUpdate() {
        return false;
    }
    
    public float getCurrentMultiplier() {
        return this.currentMultiplier;
    }
    
    public double getAngle() {
        return this.angle;
    }
    
    public boolean isBlacklistDimension() {
        return this.isBlacklistDimension;
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return TileEntityWindGenerator.SLOTS;
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        return ChargeUtils.canBeCharged(stack);
    }
    
    static {
        SLOTS = new int[] { 0 };
        methods = new String[] { "getEnergy", "getOutput", "getMaxEnergy", "getEnergyNeeded", "getMultiplier" };
    }
}
