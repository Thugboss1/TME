// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item;

import ic2.core.block.state.IIdProvider;
import ic2.core.util.StackUtil;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.EnumAction;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.ref.ItemName;

public class ItemBooze extends ItemIC2
{
    public String[] solidRatio;
    public String[] hopsRatio;
    public String[] timeRatioNames;
    public int[] baseDuration;
    public float[] baseIntensity;
    public static float rumStackability;
    public static int rumDuration;
    
    public ItemBooze() {
        super(ItemName.booze_mug);
        this.solidRatio = new String[] { "Watery ", "Clear ", "Lite ", "", "Strong ", "Thick ", "Stodge ", "X" };
        this.hopsRatio = new String[] { "Soup ", "Alcfree ", "White ", "", "Dark ", "Full ", "Black ", "X" };
        this.timeRatioNames = new String[] { "Brew", "Youngster", "Beer", "Ale", "Dragonblood", "Black Stuff" };
        this.baseDuration = new int[] { 300, 600, 900, 1200, 1600, 2000, 2400 };
        this.baseIntensity = new float[] { 0.4f, 0.75f, 1.0f, 1.5f, 2.0f };
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)null);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels(final ItemName name) {
        ModelLoader.setCustomMeshDefinition((Item)this, (ItemMeshDefinition)new ItemMeshDefinition() {
            public ModelResourceLocation func_178113_a(final ItemStack stack) {
                final int meta = stack.func_77960_j();
                final int type = ItemBooze.getTypeOfValue(meta);
                BoozeMugType mugType;
                if (type == 1) {
                    final int timeRatio = Math.min(ItemBooze.getTimeRatioOfBeerValue(meta), ItemBooze.this.timeRatioNames.length - 1);
                    mugType = BoozeMugType.values[timeRatio];
                }
                else {
                    if (type != 2) {
                        return null;
                    }
                    mugType = BoozeMugType.rum;
                }
                return ItemIC2.getModelLocation(name, mugType.getName());
            }
        });
        for (final BoozeMugType type : BoozeMugType.values) {
            ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)ItemIC2.getModelLocation(name, type.getName()) });
        }
    }
    
    @Override
    public String func_77653_i(final ItemStack itemstack) {
        final int meta = itemstack.func_77952_i();
        final int type = getTypeOfValue(meta);
        if (type == 1) {
            final int timeRatio = Math.min(getTimeRatioOfBeerValue(meta), this.timeRatioNames.length - 1);
            if (timeRatio == this.timeRatioNames.length - 1) {
                return this.timeRatioNames[timeRatio];
            }
            return this.solidRatio[getSolidRatioOfBeerValue(meta)] + this.hopsRatio[getHopsRatioOfBeerValue(meta)] + this.timeRatioNames[timeRatio];
        }
        else {
            if (type == 2) {
                return "Rum";
            }
            return "Zero";
        }
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World world, final EntityLivingBase living) {
        final int meta = stack.func_77952_i();
        final int type = getTypeOfValue(meta);
        if (type == 0) {
            return ItemName.mug.getItemStack(ItemMug.MugType.empty);
        }
        if (type == 1) {
            if (getTimeRatioOfBeerValue(meta) == 5) {
                return this.drinkBlackStuff(living);
            }
            final int solidRatio = getSolidRatioOfBeerValue(meta);
            final int alc = getHopsRatioOfBeerValue(meta);
            final int duration = this.baseDuration[solidRatio];
            final float intensity = this.baseIntensity[getTimeRatioOfBeerValue(meta)];
            if (living instanceof EntityPlayer) {
                ((EntityPlayer)living).func_71024_bL().func_75122_a(6 - alc, solidRatio * 0.15f);
            }
            final int max = (int)(intensity * (alc * 0.5f));
            final PotionEffect slow = living.func_70660_b(MobEffects.field_76419_f);
            int level = -1;
            if (slow != null) {
                level = slow.func_76458_c();
            }
            this.amplifyEffect(living, MobEffects.field_76419_f, max, intensity, duration);
            if (level > -1) {
                this.amplifyEffect(living, MobEffects.field_76420_g, max, intensity, duration);
                if (level > 0) {
                    this.amplifyEffect(living, MobEffects.field_76421_d, max / 2, intensity, duration);
                    if (level > 1) {
                        this.amplifyEffect(living, MobEffects.field_76429_m, max - 1, intensity, duration);
                        if (level > 2) {
                            this.amplifyEffect(living, MobEffects.field_76431_k, 0, intensity, duration);
                            if (level > 3) {
                                living.func_70690_d(new PotionEffect(MobEffects.field_76433_i, 1, living.func_130014_f_().field_73012_v.nextInt(3)));
                            }
                        }
                    }
                }
            }
        }
        if (type == 2) {
            if (getProgressOfRumValue(meta) < 100) {
                this.drinkBlackStuff(living);
            }
            else {
                this.amplifyEffect(living, MobEffects.field_76426_n, 0, ItemBooze.rumStackability, ItemBooze.rumDuration);
                final PotionEffect def = living.func_70660_b(MobEffects.field_76429_m);
                int level2 = -1;
                if (def != null) {
                    level2 = def.func_76458_c();
                }
                this.amplifyEffect(living, MobEffects.field_76429_m, 2, ItemBooze.rumStackability, ItemBooze.rumDuration);
                if (level2 >= 0) {
                    this.amplifyEffect(living, MobEffects.field_76440_q, 0, ItemBooze.rumStackability, ItemBooze.rumDuration);
                }
                if (level2 >= 1) {
                    this.amplifyEffect(living, MobEffects.field_76431_k, 0, ItemBooze.rumStackability, ItemBooze.rumDuration);
                }
            }
        }
        return ItemName.mug.getItemStack(ItemMug.MugType.empty);
    }
    
    public void amplifyEffect(final EntityLivingBase living, final Potion potion, final int max, final float intensity, int duration) {
        final PotionEffect eff = living.func_70660_b(potion);
        if (eff == null) {
            living.func_70690_d(new PotionEffect(potion, duration, 0));
        }
        else {
            int currentDuration = eff.func_76459_b();
            int maxnewdur = (int)(duration * (1.0f + intensity * 2.0f) - currentDuration) / 2;
            if (maxnewdur < 0) {
                maxnewdur = 0;
            }
            if (maxnewdur < duration) {
                duration = maxnewdur;
            }
            currentDuration += duration;
            int newamp = eff.func_76458_c();
            if (newamp < max) {
                ++newamp;
            }
            living.func_70690_d(new PotionEffect(potion, currentDuration, newamp));
        }
    }
    
    public ItemStack drinkBlackStuff(final EntityLivingBase living) {
        switch (living.func_130014_f_().field_73012_v.nextInt(6)) {
            case 1: {
                living.func_70690_d(new PotionEffect(MobEffects.field_76431_k, 1200, 0));
                break;
            }
            case 2: {
                living.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 2400, 0));
                break;
            }
            case 3: {
                living.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 2400, 0));
                break;
            }
            case 4: {
                living.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 200, 2));
                break;
            }
            case 5: {
                living.func_70690_d(new PotionEffect(MobEffects.field_76433_i, 1, living.func_130014_f_().field_73012_v.nextInt(4)));
                break;
            }
        }
        return ItemName.mug.getItemStack(ItemMug.MugType.empty);
    }
    
    public int func_77626_a(final ItemStack itemstack) {
        return 32;
    }
    
    public EnumAction func_77661_b(final ItemStack itemstack) {
        return EnumAction.DRINK;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)StackUtil.get(player, hand));
    }
    
    public static int getTypeOfValue(final int value) {
        return unpackValue(value, 0, 2);
    }
    
    public static int getAmountOfValue(final int value) {
        if (getTypeOfValue(value) == 0) {
            return 0;
        }
        return unpackValue(value, 2, 5) + 1;
    }
    
    public static int getSolidRatioOfBeerValue(final int value) {
        return unpackValue(value, 7, 3);
    }
    
    public static int getHopsRatioOfBeerValue(final int value) {
        return unpackValue(value, 10, 3);
    }
    
    public static int getTimeRatioOfBeerValue(final int value) {
        return unpackValue(value, 13, 3);
    }
    
    public static int getProgressOfRumValue(final int value) {
        return unpackValue(value, 7, 7);
    }
    
    private static int unpackValue(int value, final int bitshift, final int take) {
        value >>>= bitshift;
        final int mask = (1 << take) - 1;
        return value & mask;
    }
    
    static {
        ItemBooze.rumStackability = 2.0f;
        ItemBooze.rumDuration = 600;
    }
    
    private enum BoozeMugType implements IIdProvider
    {
        beer_brew, 
        beer_youngster, 
        beer_beer, 
        beer_ale, 
        beer_dragon_blood, 
        beer_black_stuff, 
        rum;
        
        public static final BoozeMugType[] values;
        
        @Override
        public String getName() {
            return this.name();
        }
        
        @Override
        public int getId() {
            throw new UnsupportedOperationException();
        }
        
        static {
            values = values();
        }
    }
}
