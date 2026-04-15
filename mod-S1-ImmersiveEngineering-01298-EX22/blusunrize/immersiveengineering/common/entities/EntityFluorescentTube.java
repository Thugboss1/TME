// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import elucent.albedo.lighting.Light;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTeslaCoil;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.MoverType;
import blusunrize.immersiveengineering.common.items.ItemFluorescentTube;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.fml.common.Optional;
import elucent.albedo.lighting.ILightProvider;
import blusunrize.immersiveengineering.api.tool.ITeslaEntity;
import net.minecraft.entity.Entity;

@Optional.Interface(iface = "elucent.albedo.lighting.ILightProvider", modid = "albedo")
public class EntityFluorescentTube extends Entity implements ITeslaEntity, ILightProvider
{
    private static final DataParameter<Boolean> dataMarker_active;
    private static final DataParameter<Float> dataMarker_r;
    private static final DataParameter<Float> dataMarker_g;
    private static final DataParameter<Float> dataMarker_b;
    private static final DataParameter<Float> dataMarker_angleHorizontal;
    private int timer;
    public boolean active;
    public float[] rgb;
    boolean firstTick;
    public float angleHorizontal;
    public float tubeLength;
    
    public EntityFluorescentTube(final World world, final ItemStack tube, final float angleVert) {
        this(world);
        this.field_70177_z = angleVert;
        this.rgb = ItemFluorescentTube.getRGB(tube);
    }
    
    public EntityFluorescentTube(final World world) {
        super(world);
        this.timer = 0;
        this.active = false;
        this.rgb = new float[4];
        this.firstTick = true;
        this.angleHorizontal = 0.0f;
        this.tubeLength = 1.5f;
        this.func_70105_a(this.tubeLength / 2.0f, 1.0f + this.tubeLength / 2.0f);
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_70181_x -= 0.03999999910593033;
        this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.field_70159_w *= 0.9800000190734863;
        this.field_70181_x *= 0.9800000190734863;
        this.field_70179_y *= 0.9800000190734863;
        if (this.field_70122_E) {
            this.field_70159_w *= 0.699999988079071;
            this.field_70179_y *= 0.699999988079071;
            this.field_70181_x *= -0.5;
        }
        if (this.firstTick && !this.field_70170_p.field_72995_K && this.rgb != null) {
            this.field_70180_af.func_187227_b((DataParameter)EntityFluorescentTube.dataMarker_r, (Object)this.rgb[0]);
            this.field_70180_af.func_187227_b((DataParameter)EntityFluorescentTube.dataMarker_g, (Object)this.rgb[1]);
            this.field_70180_af.func_187227_b((DataParameter)EntityFluorescentTube.dataMarker_b, (Object)this.rgb[2]);
            this.field_70180_af.func_187227_b((DataParameter)EntityFluorescentTube.dataMarker_angleHorizontal, (Object)this.angleHorizontal);
            this.firstTick = false;
        }
        if (this.timer > 0 && !this.field_70170_p.field_72995_K) {
            --this.timer;
            if (this.timer <= 0) {
                this.field_70180_af.func_187227_b((DataParameter)EntityFluorescentTube.dataMarker_active, (Object)false);
            }
        }
        if (this.field_70170_p.field_72995_K) {
            this.active = (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityFluorescentTube.dataMarker_active);
            this.rgb = new float[] { (float)this.field_70180_af.func_187225_a((DataParameter)EntityFluorescentTube.dataMarker_r), (float)this.field_70180_af.func_187225_a((DataParameter)EntityFluorescentTube.dataMarker_g), (float)this.field_70180_af.func_187225_a((DataParameter)EntityFluorescentTube.dataMarker_b) };
            this.angleHorizontal = (float)this.field_70180_af.func_187225_a((DataParameter)EntityFluorescentTube.dataMarker_angleHorizontal);
        }
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityFluorescentTube.dataMarker_r, (Object)1.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityFluorescentTube.dataMarker_g, (Object)1.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityFluorescentTube.dataMarker_b, (Object)1.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityFluorescentTube.dataMarker_active, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityFluorescentTube.dataMarker_angleHorizontal, (Object)0.0f);
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        final NBTTagCompound comp = nbt.func_74775_l("nbt");
        this.rgb = new float[] { comp.func_74760_g("r"), comp.func_74760_g("g"), comp.func_74760_g("b") };
        this.angleHorizontal = nbt.func_74760_g("angleHor");
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        final NBTTagCompound comp = new NBTTagCompound();
        comp.func_74776_a("r", this.rgb[0]);
        comp.func_74776_a("g", this.rgb[1]);
        comp.func_74776_a("b", this.rgb[2]);
        nbt.func_74782_a("nbt", (NBTBase)comp);
        nbt.func_74776_a("angleHor", this.angleHorizontal);
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        if (!this.field_70128_L && !this.field_70170_p.field_72995_K) {
            final ItemStack tube = new ItemStack((Item)IEContent.itemFluorescentTube);
            ItemFluorescentTube.setRGB(tube, this.rgb);
            final EntityItem ent = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, tube);
            this.field_70170_p.func_72838_d((Entity)ent);
            this.func_70106_y();
        }
        return super.func_70097_a(source, amount);
    }
    
    public boolean func_70067_L() {
        return !this.field_70128_L;
    }
    
    public AxisAlignedBB func_174813_aQ() {
        return super.func_174813_aQ();
    }
    
    public void onHit(final TileEntity te, final boolean lowPower) {
        if (te instanceof TileEntityTeslaCoil && ((TileEntityTeslaCoil)te).energyStorage.extractEnergy(1, false) > 0) {
            this.timer = 35;
            this.field_70180_af.func_187227_b((DataParameter)EntityFluorescentTube.dataMarker_active, (Object)true);
        }
    }
    
    public EnumActionResult func_184199_a(final EntityPlayer player, final Vec3d targetVec3, final EnumHand hand) {
        if (Utils.isHammer(player.func_184586_b(hand))) {
            this.angleHorizontal += (player.func_70093_af() ? 10 : 1);
            this.angleHorizontal %= 360.0f;
            this.field_70180_af.func_187227_b((DataParameter)EntityFluorescentTube.dataMarker_angleHorizontal, (Object)this.angleHorizontal);
            return EnumActionResult.SUCCESS;
        }
        return super.func_184199_a(player, targetVec3, hand);
    }
    
    public Light provideLight() {
        return this.active ? Light.builder().pos((Entity)this).radius(10.0f).color(this.rgb[0], this.rgb[1], this.rgb[2]).build() : null;
    }
    
    static {
        dataMarker_active = EntityDataManager.func_187226_a((Class)EntityFluorescentTube.class, DataSerializers.field_187198_h);
        dataMarker_r = EntityDataManager.func_187226_a((Class)EntityFluorescentTube.class, DataSerializers.field_187193_c);
        dataMarker_g = EntityDataManager.func_187226_a((Class)EntityFluorescentTube.class, DataSerializers.field_187193_c);
        dataMarker_b = EntityDataManager.func_187226_a((Class)EntityFluorescentTube.class, DataSerializers.field_187193_c);
        dataMarker_angleHorizontal = EntityDataManager.func_187226_a((Class)EntityFluorescentTube.class, DataSerializers.field_187193_c);
    }
}
