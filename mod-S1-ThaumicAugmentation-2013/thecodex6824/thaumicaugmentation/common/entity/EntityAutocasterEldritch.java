// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.Collection;
import thecodex6824.thaumicaugmentation.api.TALootTables;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.Iterator;
import net.minecraft.util.EnumHand;
import thaumcraft.common.items.casters.ItemFocus;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import thaumcraft.common.items.casters.foci.FocusMediumBolt;
import thaumcraft.api.casters.IFocusElement;
import thaumcraft.api.casters.FocusMediumRoot;
import thaumcraft.api.casters.FocusPackage;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.TAItems;
import javax.annotation.Nullable;
import net.minecraft.entity.IEntityLivingData;
import thaumcraft.common.items.casters.foci.FocusEffectFlux;
import thaumcraft.common.items.casters.foci.FocusMediumProjectile;
import thaumcraft.common.items.casters.foci.FocusEffectCurse;
import thecodex6824.thaumicaugmentation.common.item.foci.FocusEffectWater;
import thaumcraft.common.items.casters.foci.FocusEffectFrost;
import thaumcraft.common.items.casters.foci.FocusEffectFire;
import thaumcraft.common.items.casters.foci.FocusEffectEarth;
import thaumcraft.common.items.casters.foci.FocusEffectAir;
import java.util.List;
import thecodex6824.thaumicaugmentation.common.util.WeightedRandom;
import thaumcraft.api.casters.FocusNode;
import net.minecraft.world.DifficultyInstance;
import java.util.Random;
import thaumcraft.common.entities.monster.cult.EntityCultistPortalLesser;
import thaumcraft.common.entities.monster.boss.EntityCultistPortalGreater;
import thaumcraft.common.entities.monster.cult.EntityCultist;
import thaumcraft.common.entities.monster.boss.EntityCultistLeader;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.common.entities.monster.EntityEldritchGuardian;
import thaumcraft.common.entities.monster.boss.EntityEldritchGolem;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import thaumcraft.common.entities.monster.boss.EntityEldritchWarden;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import com.google.common.collect.ImmutableList;
import thaumcraft.api.entities.IEldritchMob;
import net.minecraft.entity.monster.IMob;

public class EntityAutocasterEldritch extends EntityAutocasterBase implements IMob, IEldritchMob
{
    protected static final ImmutableList<Integer> FOCUS_RANGE;
    protected static final String[] PREFIXES;
    protected static final String[] SUFFIXES;
    protected static final String[] CONJUNCTIONS;
    protected static final String[] WORDS;
    
    public EntityAutocasterEldritch(final World world) {
        super(world);
        this.field_70728_aV = 15;
        this.func_184642_a(EntityEquipmentSlot.MAINHAND, 0.01f);
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIWatchTarget());
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityEldritchWarden.class, 12.0f));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityEldritchGolem.class, 12.0f));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityEldritchGuardian.class, 12.0f));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 12.0f));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, true));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCultistLeader.class, true));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCultist.class, true));
        this.field_70715_bh.func_75776_a(4, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCultistPortalGreater.class, true));
        this.field_70715_bh.func_75776_a(4, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCultistPortalLesser.class, true));
    }
    
    protected void addWord(final Random rand, final StringBuilder builder) {
        if (rand.nextInt(5) == 0) {
            builder.append(EntityAutocasterEldritch.PREFIXES[rand.nextInt(EntityAutocasterEldritch.PREFIXES.length)]);
        }
        builder.append(EntityAutocasterEldritch.WORDS[rand.nextInt(EntityAutocasterEldritch.WORDS.length)]);
        if (rand.nextInt(5) == 0) {
            builder.append(EntityAutocasterEldritch.SUFFIXES[rand.nextInt(EntityAutocasterEldritch.SUFFIXES.length)]);
        }
    }
    
    protected String getRandomFocusName(final Random rand) {
        int words = rand.nextInt(10);
        if (words == 9) {
            words = 3;
        }
        else if (words >= 2) {
            words = 2;
        }
        else {
            words = 1;
        }
        final StringBuilder str = new StringBuilder();
        for (int i = 0; i < words; ++i) {
            this.addWord(rand, str);
            if (i != words - 1) {
                str.append(" ");
                if (rand.nextInt(5) == 0) {
                    str.append(EntityAutocasterEldritch.CONJUNCTIONS[rand.nextInt(EntityAutocasterEldritch.CONJUNCTIONS.length)] + " ");
                }
            }
        }
        return str.toString();
    }
    
    protected FocusNode generateEffectForDifficulty(final DifficultyInstance difficulty, final Random rand, final FocusNode medium) {
        final ImmutableList<Integer> weights = (ImmutableList<Integer>)ImmutableList.of((Object)2, (Object)2, (Object)2, (Object)2, (Object)1, (Object)1, (Object)this.field_70170_p.func_175659_aa().func_151525_a());
        final WeightedRandom<Integer> picker = new WeightedRandom<Integer>((List<Integer>)EntityAutocasterEldritch.FOCUS_RANGE, (List<Integer>)weights);
        FocusNode effect = null;
        switch (picker.get(rand)) {
            case 0: {
                effect = (FocusNode)new FocusEffectAir();
                effect.getSetting("power").setValue(5);
                break;
            }
            case 1: {
                effect = (FocusNode)new FocusEffectEarth();
                effect.getSetting("power").setValue(5);
                break;
            }
            case 2: {
                effect = (FocusNode)new FocusEffectFire();
                effect.getSetting("power").setValue(5);
                effect.getSetting("duration").setValue(rand.nextInt(3) + 3);
                break;
            }
            case 3: {
                effect = (FocusNode)new FocusEffectFrost();
                effect.getSetting("power").setValue(5);
                effect.getSetting("duration").setValue(rand.nextInt(6) + 5);
                break;
            }
            case 4: {
                effect = (FocusNode)new FocusEffectWater();
                effect.getSetting("power").setValue(5);
                break;
            }
            case 5: {
                effect = (FocusNode)new FocusEffectCurse();
                effect.getSetting("power").setValue(5);
                int durationOffset = 5;
                if (medium instanceof FocusMediumProjectile) {
                    final FocusMediumProjectile p = (FocusMediumProjectile)medium;
                    if (p.getSetting("speed").getValue() == 5 && p.getSetting("option").getValue() == 2) {
                        durationOffset = 4;
                    }
                }
                effect.getSetting("duration").setValue(rand.nextInt(6) + durationOffset);
                break;
            }
            default: {
                effect = (FocusNode)new FocusEffectFlux();
                effect.getSetting("power").setValue(5);
                break;
            }
        }
        return effect;
    }
    
    @Nullable
    public IEntityLivingData func_180482_a(final DifficultyInstance difficulty, @Nullable final IEntityLivingData livingdata) {
        return this.onInitialSpawn(difficulty, livingdata, false);
    }
    
    @Nullable
    public IEntityLivingData onInitialSpawn(final DifficultyInstance difficulty, @Nullable final IEntityLivingData livingdata, final boolean randomFocus) {
        if (!this.field_70170_p.field_72995_K) {
            Random random = null;
            if (!randomFocus) {
                random = new Random(this.field_70170_p.func_72905_C());
                final long xSeed = random.nextLong();
                final long ySeed = random.nextLong();
                final long zSeed = random.nextLong();
                random.setSeed(xSeed * (int)this.field_70165_t + ySeed * (int)this.field_70163_u + zSeed * (int)this.field_70161_v ^ this.field_70170_p.func_72905_C());
            }
            else {
                random = this.field_70146_Z;
            }
            final ItemStack focus = new ItemStack(TAItems.FOCUS_ANCIENT);
            final FocusPackage core = new FocusPackage();
            final FocusNode root = (FocusNode)new FocusMediumRoot();
            core.addNode((IFocusElement)root);
            FocusNode medium = null;
            if (random.nextBoolean()) {
                medium = (FocusNode)new FocusMediumBolt();
            }
            else {
                medium = (FocusNode)new FocusMediumProjectile();
                medium.getSetting("speed").setValue(random.nextInt(3) + 3);
                final int special = random.nextInt(10);
                if (special >= 8) {
                    medium.getSetting("option").setValue(2);
                }
                else if (special >= 6) {
                    medium.getSetting("option").setValue(1);
                }
            }
            medium.setParent(root);
            core.addNode((IFocusElement)medium);
            final FocusNode effect = this.generateEffectForDifficulty(difficulty, random, medium);
            effect.setParent(medium);
            core.addNode((IFocusElement)effect);
            focus.func_151001_c(this.getRandomFocusName(random));
            int complexity = 0;
            final Object2IntOpenHashMap<String> nodeCounts = (Object2IntOpenHashMap<String>)new Object2IntOpenHashMap(core.nodes.size());
            for (final IFocusElement node : core.nodes) {
                if (node instanceof FocusNode) {
                    final int count = (int)nodeCounts.getOrDefault((Object)node.getKey(), (Object)0) + 2;
                    final double complexityMultiplier = 0.5 * count;
                    nodeCounts.addTo((Object)node.getKey(), 1);
                    complexity += (int)(((FocusNode)node).getComplexity() * complexityMultiplier);
                }
            }
            core.setComplexity(complexity);
            ItemFocus.setPackage(focus, core);
            this.func_184611_a(EnumHand.MAIN_HAND, focus);
        }
        return super.func_180482_a(difficulty, livingdata);
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(35.0);
    }
    
    public int func_70658_aO() {
        return 8;
    }
    
    public boolean func_184191_r(final Entity entity) {
        if (this.func_96124_cp() != null) {
            return super.func_184191_r(entity);
        }
        return entity instanceof IEldritchMob;
    }
    
    @Override
    protected void dropItemFromPlacement() {
    }
    
    @Override
    protected int getHealRate() {
        return 80;
    }
    
    @Override
    protected boolean isDisabled() {
        return false;
    }
    
    public ItemStack getPickedResult(final RayTraceResult target) {
        return new ItemStack(TAItems.AUTOCASTER_PLACER, 1, 1);
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return TALootTables.AUTOCASTER_ELDRITCH;
    }
    
    static {
        FOCUS_RANGE = ImmutableList.copyOf((Collection)IntStream.range(0, 7).boxed().collect((Collector<? super Integer, ?, List<? super Integer>>)Collectors.toList()));
        PREFIXES = new String[] { "c", "f'", "h'", "na", "nafl", "ng", "nnn", "ph'", "y" };
        SUFFIXES = new String[] { "agl", "nyth", "og", "oth" };
        CONJUNCTIONS = new String[] { "mg" };
        WORDS = new String[] { "ah", "'ai", "athg", "'bthnk", "bug", "ch'", "chtenff", "ebumna", "ee", "ehye", "ep", "'fhalma", "fhtagn", "fm'latgh", "ftaghu", "geb", "gnaiih", "gof'nn", "goka", "gotha", "grah'n", "hafh'drn", "hai", "hlirgh", "hrii", "hupadgh", "ilyaa", "k'yarnak", "kadishtu", "kn'a", "li'hee", "llll", "lloig", "lw'nafh", "mnahn'", "n'gha", "n'ghft", "nglui", "nilgh'ri", "nog", "nw", "ooboshu", "orr'e", "phlegeth", "r'luh", "ron", "s'uhn", "sgn'wahl", "shagg", "shogg", "shtunggli", "shugg", "sll'ha", "stell'bsna", "syha'h", "tharanak", "throd", "uaaah", "uh'e", "uln", "vulgtlagln", "vulgtm", "wgah'n", "y'hah", "ya", "zhro" };
    }
}
