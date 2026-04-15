// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import java.util.Arrays;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;

public class TileAnimatedTorch extends TileMod implements ITickable
{
    public static final String TAG_SIDE = "side";
    public static final String TAG_ROTATING = "rotating";
    public static final String TAG_ROTATION_TICKS = "rotationTicks";
    public static final String TAG_ANGLE_PER_TICK = "anglePerTick";
    public static final String TAG_TORCH_MODE = "torchMode";
    public static final String TAG_NEXT_RANDOM_ROTATION = "nextRandomRotation";
    public static final EnumFacing[] SIDES;
    public int side;
    public double rotation;
    public boolean rotating;
    public double lastTickRotation;
    public int nextRandomRotation;
    public int currentRandomRotation;
    private int rotationTicks;
    public double anglePerTick;
    private TorchMode torchMode;
    
    public TileAnimatedTorch() {
        this.torchMode = TorchMode.TOGGLE;
    }
    
    public void onLoad() {
        if (!this.field_145850_b.field_72995_K) {
            this.nextRandomRotation = this.field_145850_b.field_73012_v.nextInt(4);
        }
    }
    
    public void handRotate() {
        if (!this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_175641_c(this.func_174877_v(), ModBlocks.animatedTorch, 0, (this.side + 1) % 4);
        }
    }
    
    public void onPlace(final EntityLivingBase entity) {
        if (entity != null) {
            this.side = Arrays.asList(TileAnimatedTorch.SIDES).indexOf(entity.func_174811_aO().func_176734_d());
        }
        this.field_145850_b.func_175685_c(this.func_174877_v().func_177972_a(TileAnimatedTorch.SIDES[this.side].func_176734_d()), this.func_145838_q(), false);
    }
    
    public void toggle() {
        if (!this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_175641_c(this.func_174877_v(), ModBlocks.animatedTorch, 0, this.torchMode.modeSwitcher.rotate(this, this.side));
            this.nextRandomRotation = this.field_145850_b.field_73012_v.nextInt(4);
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
        }
    }
    
    public void onWanded() {
        final int modeOrdinal = this.torchMode.ordinal();
        final TorchMode[] modes = TorchMode.values();
        this.torchMode = modes[(modeOrdinal + 1) % modes.length];
    }
    
    public boolean func_145842_c(final int id, final int param) {
        if (id == 0) {
            this.rotateTo(param);
            return true;
        }
        return super.func_145842_c(id, param);
    }
    
    private void rotateTo(final int side) {
        if (this.rotating) {
            return;
        }
        this.currentRandomRotation = this.nextRandomRotation;
        final int finalRotation = side * 90;
        double diff = (finalRotation - this.rotation % 360.0) % 360.0;
        if (diff < 0.0) {
            diff += 360.0;
        }
        this.rotationTicks = 4;
        this.anglePerTick = diff / this.rotationTicks;
        this.side = side;
        this.rotating = true;
        this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
        for (final EnumFacing e : EnumFacing.field_82609_l) {
            this.field_145850_b.func_175685_c(this.func_174877_v().func_177972_a(e), this.func_145838_q(), false);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        final int x = res.func_78326_a() / 2 + 10;
        final int y = res.func_78328_b() / 2 - 8;
        mc.func_175599_af().func_180450_b(new ItemStack(Blocks.field_150429_aA), x, y);
        mc.field_71466_p.func_175063_a(I18n.func_74838_a("botania.animatedTorch." + this.torchMode.name().toLowerCase()), (float)(x + 18), (float)(y + 6), 16729156);
    }
    
    public void func_73660_a() {
        if (this.rotating) {
            this.lastTickRotation = this.rotation;
            this.rotation = (this.rotation + this.anglePerTick) % 360.0;
            --this.rotationTicks;
            if (this.rotationTicks <= 0) {
                this.rotating = false;
                this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
                for (final EnumFacing e : EnumFacing.field_82609_l) {
                    this.field_145850_b.func_175685_c(this.func_174877_v().func_177972_a(e), this.func_145838_q(), false);
                }
            }
        }
        else {
            this.rotation = this.side * 90;
        }
        if (this.field_145850_b.field_72995_K) {
            final int amt = this.rotating ? 3 : ((Math.random() < 0.1) ? 1 : 0);
            final double x = this.func_174877_v().func_177958_n() + 0.5 + Math.cos((this.rotation + 90.0) / 180.0 * 3.141592653589793) * 0.35;
            final double y = this.func_174877_v().func_177956_o() + 0.2;
            final double z = this.func_174877_v().func_177952_p() + 0.5 + Math.sin((this.rotation + 90.0) / 180.0 * 3.141592653589793) * 0.35;
            for (int i = 0; i < amt; ++i) {
                this.field_145850_b.func_175688_a(EnumParticleTypes.REDSTONE, x, y, z, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("side", this.side);
        cmp.func_74757_a("rotating", this.rotating);
        cmp.func_74768_a("rotationTicks", this.rotationTicks);
        cmp.func_74780_a("anglePerTick", this.anglePerTick);
        cmp.func_74768_a("torchMode", this.torchMode.ordinal());
        cmp.func_74768_a("nextRandomRotation", this.nextRandomRotation);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.side = cmp.func_74762_e("side");
        this.rotating = cmp.func_74767_n("rotating");
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            this.rotationTicks = cmp.func_74762_e("rotationTicks");
        }
        this.anglePerTick = cmp.func_74769_h("anglePerTick");
        this.nextRandomRotation = cmp.func_74762_e("nextRandomRotation");
        final int modeOrdinal = cmp.func_74762_e("torchMode");
        final TorchMode[] modes = TorchMode.values();
        this.torchMode = modes[modeOrdinal % modes.length];
    }
    
    static {
        SIDES = new EnumFacing[] { EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST };
    }
    
    public enum TorchMode
    {
        TOGGLE((t, i) -> (i + 2) % 4), 
        ROTATE((t, i) -> (i + 1) % 4), 
        RANDOM((t, i) -> t.currentRandomRotation);
        
        public final RotationHandler modeSwitcher;
        
        private TorchMode(final RotationHandler modeSwitcher) {
            this.modeSwitcher = modeSwitcher;
        }
        
        private interface RotationHandler
        {
            int rotate(final TileAnimatedTorch p0, final int p1);
        }
    }
}
