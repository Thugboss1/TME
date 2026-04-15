// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.common.entities.EntityRailgunShot;
import blusunrize.immersiveengineering.api.Lib;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershot;
import blusunrize.immersiveengineering.api.tool.IElectricEquipment;
import net.minecraft.util.DamageSource;

public class IEDamageSources
{
    public static DamageSource acid;
    public static DamageSource crusher;
    public static DamageSource razorWire;
    public static DamageSource razorShock;
    public static DamageSource wireShock;
    private static final IElectricEquipment.ElectricSource TC_LOW;
    private static final IElectricEquipment.ElectricSource TC_HIGH;
    
    public static DamageSource causeCasullDamage(final EntityRevolvershot shot, final Entity shooter) {
        if (shooter == null) {
            return new TurretDamageSource(Lib.DMG_RevolverCasull);
        }
        return (DamageSource)new IEDamageSource_Indirect(Lib.DMG_RevolverCasull, shot, shooter);
    }
    
    public static DamageSource causePiercingDamage(final EntityRevolvershot shot, final Entity shooter) {
        if (shooter == null) {
            return new TurretDamageSource(Lib.DMG_RevolverAP).func_76348_h();
        }
        return new IEDamageSource_Indirect(Lib.DMG_RevolverAP, shot, shooter).func_76348_h();
    }
    
    public static DamageSource causeBuckshotDamage(final EntityRevolvershot shot, final Entity shooter) {
        if (shooter == null) {
            return new TurretDamageSource(Lib.DMG_RevolverBuck);
        }
        return (DamageSource)new IEDamageSource_Indirect(Lib.DMG_RevolverBuck, shot, shooter);
    }
    
    public static DamageSource causeDragonsbreathDamage(final EntityRevolvershot shot, final Entity shooter) {
        if (shooter == null) {
            return new TurretDamageSource(Lib.DMG_RevolverDragon).func_76361_j();
        }
        return new IEDamageSource_Indirect(Lib.DMG_RevolverDragon, shot, shooter).func_76361_j();
    }
    
    public static DamageSource causeHomingDamage(final EntityRevolvershot shot, final Entity shooter) {
        if (shooter == null) {
            return new TurretDamageSource(Lib.DMG_RevolverHoming);
        }
        return (DamageSource)new IEDamageSource_Indirect(Lib.DMG_RevolverHoming, shot, shooter);
    }
    
    public static DamageSource causeWolfpackDamage(final EntityRevolvershot shot, final Entity shooter) {
        if (shooter == null) {
            return new TurretDamageSource(Lib.DMG_RevolverWolfpack);
        }
        return (DamageSource)new IEDamageSource_Indirect(Lib.DMG_RevolverWolfpack, shot, shooter);
    }
    
    public static DamageSource causeSilverDamage(final EntityRevolvershot shot, final Entity shooter) {
        if (shooter == null) {
            return new TurretDamageSource(Lib.DMG_RevolverSilver);
        }
        return (DamageSource)new IEDamageSource_Indirect(Lib.DMG_RevolverSilver, shot, shooter);
    }
    
    public static DamageSource causePotionDamage(final EntityRevolvershot shot, final Entity shooter) {
        if (shooter == null) {
            return new TurretDamageSource(Lib.DMG_RevolverPotion);
        }
        return (DamageSource)new IEDamageSource_Indirect(Lib.DMG_RevolverPotion, shot, shooter);
    }
    
    public static ElectricDamageSource causeTeslaDamage(final float amount, final boolean lowPower) {
        return new ElectricDamageSource(Lib.DMG_Tesla, lowPower ? IEDamageSources.TC_LOW : IEDamageSources.TC_HIGH, amount);
    }
    
    public static ElectricDamageSource causeWireDamage(final float amount, final IElectricEquipment.ElectricSource source) {
        return new ElectricDamageSource(Lib.DMG_WireShock, source, amount);
    }
    
    public static DamageSource causeRailgunDamage(final EntityRailgunShot shot, final Entity shooter) {
        return new IEDamageSource_Indirect(Lib.DMG_Railgun, (Entity)shot, shooter).func_76348_h();
    }
    
    public static DamageSource causeTeslaPrimaryDamage() {
        return new IEDamageSource(Lib.DMG_Tesla_prim).func_76348_h();
    }
    
    static {
        IEDamageSources.acid = new IEDamageSource(Lib.DMG_Acid);
        IEDamageSources.crusher = new IEDamageSource(Lib.DMG_Crusher);
        IEDamageSources.razorWire = new IEDamageSource(Lib.DMG_RazorWire);
        IEDamageSources.razorShock = new IEDamageSource(Lib.DMG_RazorShock);
        IEDamageSources.wireShock = new ElectricDamageSource(Lib.DMG_WireShock, WireType.COPPER.getElectricSource(), 1.0f);
        TC_LOW = new IElectricEquipment.ElectricSource(0.25f);
        TC_HIGH = new IElectricEquipment.ElectricSource(2.0f);
    }
    
    public static class IEDamageSource_Indirect extends EntityDamageSourceIndirect
    {
        public IEDamageSource_Indirect(final String tag, final Entity shot, final Entity shooter) {
            super(tag, shot, shooter);
        }
    }
    
    public static class IEDamageSource_Direct extends EntityDamageSource
    {
        public IEDamageSource_Direct(final String tag, final Entity attacker) {
            super(tag, attacker);
        }
    }
    
    public static class IEDamageSource extends DamageSource
    {
        public IEDamageSource(final String tag) {
            super(tag);
        }
    }
    
    public static class ElectricDamageSource extends DamageSource
    {
        public IElectricEquipment.ElectricSource source;
        public float dmg;
        
        public ElectricDamageSource(final String tag, final IElectricEquipment.ElectricSource source, final float amount) {
            super(tag);
            this.source = source;
            this.dmg = amount;
            this.func_76348_h();
        }
        
        public boolean apply(final Entity e) {
            if (e instanceof EntityLivingBase) {
                IElectricEquipment.applyToEntity((EntityLivingBase)e, this, this.source);
            }
            if (this.dmg > 0.0f) {
                e.func_70097_a((DamageSource)this, this.dmg);
            }
            return this.dmg > 0.0f;
        }
    }
    
    public static class TurretDamageSource extends IEDamageSource
    {
        public TurretDamageSource(final String damageTypeIn) {
            super(damageTypeIn);
        }
        
        public ITextComponent func_151519_b(final EntityLivingBase entityLivingBaseIn) {
            final String s = "death.attack." + this.field_76373_n + ".turret";
            return (ITextComponent)new TextComponentTranslation(s, new Object[] { entityLivingBaseIn.func_145748_c_() });
        }
    }
}
