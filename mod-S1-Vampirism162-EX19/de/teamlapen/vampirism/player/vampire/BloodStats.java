// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire;

import net.minecraft.entity.ai.attributes.IAttributeInstance;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.FoodStats;
import net.minecraft.util.DamageSource;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.world.EnumDifficulty;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.player.vampire.IBloodStats;

public class BloodStats implements IBloodStats
{
    private static final String TAG = "BloodStats";
    private final EntityPlayer player;
    private int maxBlood;
    private int bloodLevel;
    private float bloodSaturationLevel;
    private float bloodExhaustionLevel;
    private int bloodTimer;
    private int prevBloodLevel;
    private boolean changed;
    
    BloodStats(final EntityPlayer player) {
        this.maxBlood = 20;
        this.bloodLevel = 20;
        this.bloodSaturationLevel = 5.0f;
        this.prevBloodLevel = 20;
        this.changed = false;
        this.player = player;
    }
    
    @Override
    public int getBloodLevel() {
        return this.bloodLevel;
    }
    
    void setBloodLevel(final int amt) {
        this.bloodLevel = ((amt < 0) ? 0 : ((amt > this.maxBlood) ? this.maxBlood : amt));
        this.changed = true;
    }
    
    @Override
    public int getMaxBlood() {
        return this.maxBlood;
    }
    
    void setMaxBlood(final int maxBlood) {
        this.maxBlood = Math.max(1, maxBlood);
        if (this.bloodLevel > maxBlood) {
            this.bloodLevel = maxBlood;
        }
        this.changed = true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getPrevBloodLevel() {
        return this.prevBloodLevel;
    }
    
    @Override
    public boolean needsBlood() {
        return this.bloodLevel < this.maxBlood;
    }
    
    public boolean onUpdate() {
        final FoodStats foodStats = this.player.func_71024_bL();
        foodStats.func_75114_a(10);
        final EnumDifficulty enumDifficulty = this.player.func_130014_f_().func_175659_aa();
        final float exhaustion = foodStats.field_75126_c;
        foodStats.field_75126_c = 0.0f;
        this.addExhaustion(exhaustion);
        this.prevBloodLevel = this.bloodLevel;
        if (this.bloodExhaustionLevel > 4.0f) {
            this.bloodExhaustionLevel -= 4.0f;
            if (this.bloodSaturationLevel > 0.0f) {
                this.bloodSaturationLevel = Math.max(this.bloodSaturationLevel - 1.0f, 0.0f);
            }
            else if (enumDifficulty != EnumDifficulty.PEACEFUL || Balance.vp.BLOOD_USAGE_PEACEFUL) {
                this.bloodLevel = Math.max(this.bloodLevel - 1, 0);
            }
        }
        final boolean regen = this.player.func_130014_f_().func_82736_K().func_82766_b("naturalRegeneration");
        if (regen && this.bloodSaturationLevel > 0.0f && this.player.func_70996_bM() && this.bloodLevel >= this.maxBlood) {
            ++this.bloodTimer;
            if (this.bloodTimer >= 10) {
                final float f = Math.min(this.bloodSaturationLevel, 4.0f);
                this.player.func_70691_i(f / 4.0f);
                this.addExhaustion(f, true);
                this.bloodTimer = 0;
            }
        }
        else if (regen && this.bloodLevel >= Balance.vp.BLOOD_HEALING_LEVEL && this.player.func_70996_bM()) {
            ++this.bloodTimer;
            if (this.bloodTimer >= 80) {
                this.player.func_70691_i(1.0f);
                this.addExhaustion(2.8f, true);
                this.bloodTimer = 0;
            }
        }
        else if (this.bloodLevel <= 0) {
            ++this.bloodTimer;
            if (this.bloodTimer >= 80) {
                if (this.player.func_110143_aJ() > 10.0f || enumDifficulty == EnumDifficulty.HARD || (this.player.func_110143_aJ() > 1.0f && enumDifficulty == EnumDifficulty.NORMAL)) {
                    this.player.func_70097_a(DamageSource.field_76366_f, 1.5f);
                }
                this.bloodTimer = 0;
            }
        }
        else {
            this.bloodTimer = 0;
        }
        if (this.changed || this.prevBloodLevel != this.bloodLevel) {
            this.changed = false;
            return true;
        }
        return false;
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("bloodLevel")) {
            this.bloodLevel = nbt.func_74762_e("bloodLevel");
            if (nbt.func_74764_b("bloodTimer")) {
                this.bloodTimer = nbt.func_74762_e("bloodTimer");
                this.bloodSaturationLevel = nbt.func_74760_g("bloodSaturation");
                this.bloodExhaustionLevel = nbt.func_74760_g("bloodExhaustion");
            }
            if (nbt.func_74764_b("maxBlood")) {
                this.maxBlood = nbt.func_74762_e("maxBlood");
            }
        }
    }
    
    int addBlood(final int amount, final float saturationModifier) {
        final int add = Math.min(amount, this.maxBlood - this.bloodLevel);
        this.bloodLevel += add;
        this.bloodSaturationLevel = Math.min(this.bloodSaturationLevel + add * saturationModifier * 2.0f, (float)this.bloodLevel);
        this.changed = true;
        return amount - add;
    }
    
    void addExhaustion(final float amount) {
        this.addExhaustion(amount, false);
    }
    
    void addExhaustion(final float amount, final boolean ignoreModifier) {
        VampirePlayer.get(this.player).checkAttributes(VReference.bloodExhaustion);
        final IAttributeInstance attribute = this.player.func_110148_a(VReference.bloodExhaustion);
        float mult;
        if (ignoreModifier) {
            mult = 1.0f;
        }
        else if (attribute == null) {
            VampirismMod.log.w("BloodStats", "Blood exhaustion attribute is null for player %s (%s)", this.player, (this.player == null) ? null : this.player.func_110140_aT());
            mult = (float)VReference.bloodExhaustion.func_111110_b();
        }
        else {
            mult = (float)attribute.func_111126_e();
        }
        this.bloodExhaustionLevel = Math.min(this.bloodExhaustionLevel + amount * mult, 40.0f);
    }
    
    void loadUpdate(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("maxBlood")) {
            this.setMaxBlood(nbt.func_74762_e("maxBlood"));
        }
        if (nbt.func_74764_b("bloodLevel")) {
            this.setBloodLevel(nbt.func_74762_e("bloodLevel"));
        }
    }
    
    boolean removeBlood(final int a, final boolean allowPartial) {
        if (this.bloodLevel >= a) {
            this.bloodLevel -= a;
            return this.changed = true;
        }
        if (allowPartial) {
            this.bloodLevel = 0;
        }
        return false;
    }
    
    void writeNBT(final NBTTagCompound nbt) {
        this.writeNBTBlood(nbt);
        nbt.func_74768_a("bloodTimer", this.bloodTimer);
        nbt.func_74776_a("bloodSaturation", this.bloodSaturationLevel);
        nbt.func_74776_a("bloodExhaustion", this.bloodExhaustionLevel);
        nbt.func_74768_a("maxBlood", this.maxBlood);
    }
    
    void writeNBTBlood(final NBTTagCompound nbt) {
        nbt.func_74768_a("bloodLevel", this.bloodLevel);
    }
    
    NBTTagCompound writeUpdate(final NBTTagCompound nbt) {
        nbt.func_74768_a("bloodLevel", this.bloodLevel);
        nbt.func_74768_a("maxBlood", this.maxBlood);
        return nbt;
    }
}
