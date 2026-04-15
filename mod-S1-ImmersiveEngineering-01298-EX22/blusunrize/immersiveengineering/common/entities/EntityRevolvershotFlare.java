// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import elucent.albedo.lighting.Light;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.fml.common.Optional;
import elucent.albedo.lighting.ILightProvider;

@Optional.Interface(iface = "elucent.albedo.lighting.ILightProvider", modid = "albedo")
public class EntityRevolvershotFlare extends EntityRevolvershot implements ILightProvider
{
    boolean shootUp;
    public int colour;
    private static final DataParameter<Integer> dataMarker_colour;
    private BlockPos lightPos;
    
    public EntityRevolvershotFlare(final World world) {
        super(world);
        this.shootUp = false;
        this.colour = -1;
        this.setTickLimit(400);
    }
    
    public EntityRevolvershotFlare(final World world, final double x, final double y, final double z, final double ax, final double ay, final double az, final BulletHandler.IBullet type) {
        super(world, x, y, z, ax, ay, az, type);
        this.shootUp = false;
        this.colour = -1;
        this.setTickLimit(400);
    }
    
    public EntityRevolvershotFlare(final World world, final EntityLivingBase living, final double ax, final double ay, final double az, final BulletHandler.IBullet type, final ItemStack stack) {
        super(world, living, ax, ay, az, type, stack);
        this.shootUp = false;
        this.colour = -1;
        this.setTickLimit(400);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityRevolvershotFlare.dataMarker_colour, (Object)(-1));
    }
    
    public void setColourSynced() {
        this.field_70180_af.func_187227_b((DataParameter)EntityRevolvershotFlare.dataMarker_colour, (Object)this.colour);
    }
    
    public int getColourSynced() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityRevolvershotFlare.dataMarker_colour);
    }
    
    public int getColour() {
        return this.colour;
    }
    
    @Override
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.colour < 0) {
            this.colour = this.getColourSynced();
        }
        if (this.field_70170_p.field_72995_K && this.field_70173_aa % 1 == 0) {
            final float r = (this.getColour() >> 16 & 0xFF) / 255.0f;
            final float g = (this.getColour() >> 8 & 0xFF) / 255.0f;
            final float b = (this.getColour() & 0xFF) / 255.0f;
            ImmersiveEngineering.proxy.spawnRedstoneFX(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, 1.0f, r, g, b);
            if (this.field_70173_aa > 40) {
                for (int i = 0; i < 20; ++i) {
                    final Vec3d v = new Vec3d(Utils.RAND.nextDouble() - 0.5, Utils.RAND.nextDouble() - 0.5, Utils.RAND.nextDouble() - 0.5);
                    ImmersiveEngineering.proxy.spawnRedstoneFX(this.field_70170_p, this.field_70165_t + v.field_72450_a, this.field_70163_u + v.field_72448_b, this.field_70161_v + v.field_72449_c, v.field_72450_a / 10.0, v.field_72448_b / 10.0, v.field_72449_c / 10.0, 1.0f, r, g, b);
                }
            }
        }
        if (this.field_70173_aa == 40) {
            this.field_70159_w = 0.0;
            this.field_70181_x = -0.1;
            this.field_70179_y = 0.0;
            final float r = (this.getColour() >> 16 & 0xFF) / 255.0f;
            final float g = (this.getColour() >> 8 & 0xFF) / 255.0f;
            final float b = (this.getColour() & 0xFF) / 255.0f;
            for (int i = 0; i < 80; ++i) {
                final Vec3d v = new Vec3d(((Utils.RAND.nextDouble() - 0.5) * i > 40.0) ? 2.0 : 1.0, ((Utils.RAND.nextDouble() - 0.5) * i > 40.0) ? 2.0 : 1.0, ((Utils.RAND.nextDouble() - 0.5) * i > 40.0) ? 2.0 : 1.0);
                ImmersiveEngineering.proxy.spawnRedstoneFX(this.field_70170_p, this.field_70165_t + v.field_72450_a, this.field_70163_u + v.field_72448_b, this.field_70161_v + v.field_72449_c, v.field_72450_a / 10.0, v.field_72448_b / 10.0, v.field_72449_c / 10.0, 1.0f, r, g, b);
            }
            this.lightPos = this.func_180425_c();
            for (int i = 0; i < 128; ++i) {
                if (!this.field_70170_p.func_175623_d(this.lightPos)) {
                    this.lightPos = this.lightPos.func_177981_b(6);
                    break;
                }
                this.lightPos = this.lightPos.func_177977_b();
            }
        }
    }
    
    @Override
    protected void onImpact(final RayTraceResult mop) {
        if (this.field_70173_aa <= 40) {
            if (!this.field_70170_p.field_72995_K) {
                if (mop.field_72308_g != null) {
                    if (!mop.field_72308_g.func_70045_F()) {
                        mop.field_72308_g.func_70015_d(8);
                    }
                }
                else if (mop.func_178782_a() != null) {
                    final BlockPos pos = mop.func_178782_a().func_177972_a(mop.field_178784_b);
                    if (this.field_70170_p.func_175623_d(pos)) {
                        this.field_70170_p.func_175656_a(pos, Blocks.field_150480_ab.func_176223_P());
                    }
                }
            }
            final float r = (this.getColour() >> 16 & 0xFF) / 255.0f;
            final float g = (this.getColour() >> 8 & 0xFF) / 255.0f;
            final float b = (this.getColour() & 0xFF) / 255.0f;
            for (int i = 0; i < 80; ++i) {
                final Vec3d v = new Vec3d(((Utils.RAND.nextDouble() - 0.5) * i > 40.0) ? 2.0 : 1.0, ((Utils.RAND.nextDouble() - 0.5) * i > 40.0) ? 2.0 : 1.0, ((Utils.RAND.nextDouble() - 0.5) * i > 40.0) ? 2.0 : 1.0);
                ImmersiveEngineering.proxy.spawnRedstoneFX(this.field_70170_p, this.field_70165_t + v.field_72450_a, this.field_70163_u + v.field_72448_b, this.field_70161_v + v.field_72449_c, v.field_72450_a / 10.0, v.field_72448_b / 10.0, v.field_72449_c / 10.0, 1.0f, r, g, b);
            }
        }
        this.func_70106_y();
    }
    
    @Nullable
    @Optional.Method(modid = "albedo")
    @SideOnly(Side.CLIENT)
    public Light provideLight() {
        final float r = (this.getColour() >> 16 & 0xFF) / 255.0f;
        final float g = (this.getColour() >> 8 & 0xFF) / 255.0f;
        final float b = (this.getColour() & 0xFF) / 255.0f;
        if (this.lightPos != null) {
            return Light.builder().pos(this.lightPos).radius(16.0f).color(r, g, b).build();
        }
        return Light.builder().pos((Entity)this).radius(1.0f).color(r, g, b).build();
    }
    
    static {
        dataMarker_colour = EntityDataManager.func_187226_a((Class)EntityRevolvershotFlare.class, DataSerializers.field_187192_b);
    }
}
