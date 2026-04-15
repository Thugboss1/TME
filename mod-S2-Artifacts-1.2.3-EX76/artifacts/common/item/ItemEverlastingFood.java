// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.LootEntryTable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.init.Items;
import artifacts.common.loot.functions.GenerateEverlastingFish;
import net.minecraft.world.storage.loot.conditions.RandomChance;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import artifacts.common.ModConfig;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import squeek.applecore.api.food.ItemFoodProxy;
import net.minecraft.stats.StatList;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumRarity;
import artifacts.Artifacts;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.EnumAction;
import squeek.applecore.api.food.FoodValues;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.common.Optional;
import javax.annotation.ParametersAreNonnullByDefault;
import mcp.MethodsReturnNonnullByDefault;
import net.minecraftforge.fml.common.Mod;
import squeek.applecore.api.food.IEdible;
import net.minecraft.item.Item;

@Mod.EventBusSubscriber
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
@Optional.Interface(iface = "squeek.applecore.api.food.IEdible", modid = "applecore")
public class ItemEverlastingFood extends Item implements IEdible
{
    public final String name;
    private final int amount;
    private final float saturation;
    private PotionEffect potionEffect;
    private float potionProbability;
    
    public ItemEverlastingFood(final String name, final int amount, final float saturation) {
        this.setRegistryName(name);
        this.func_77655_b("artifacts." + name);
        this.func_77637_a(CreativeTabs.field_78039_h);
        this.func_77625_d(1);
        this.name = name;
        this.amount = amount;
        this.saturation = saturation;
    }
    
    @Optional.Method(modid = "applecore")
    public FoodValues getFoodValues(final ItemStack itemStack) {
        return new FoodValues(this.amount, this.saturation);
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 32;
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.EAT;
    }
    
    protected void onFoodEaten(final ItemStack stack, final World worldIn, final EntityPlayer player) {
        if (!worldIn.field_72995_K && this.potionEffect != null && worldIn.field_73012_v.nextFloat() < this.potionProbability) {
            player.func_70690_d(new PotionEffect(this.potionEffect));
        }
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    public void registerModel() {
        Artifacts.proxy.registerItemRenderer(this, 0, this.name);
    }
    
    public EnumRarity func_77613_e(final ItemStack par1ItemStack) {
        return EnumRarity.RARE;
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World world, final EntityLivingBase entity) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (Loader.isModLoaded("applecore")) {
                this.onEatenCompatibility(stack, player);
            }
            else {
                player.func_71024_bL().func_75122_a(this.amount, this.saturation);
            }
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187739_dZ, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() * 0.1f + 0.9f);
            this.onFoodEaten(stack, world, player);
            player.func_71029_a(StatList.func_188057_b((Item)this));
        }
        return stack;
    }
    
    @Optional.Method(modid = "applecore")
    public void onEatenCompatibility(final ItemStack stack, final EntityPlayer player) {
        new ItemFoodProxy((IEdible)this).onEaten(stack, player);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack itemstack = playerIn.func_184586_b(handIn);
        if (playerIn.func_71043_e(false)) {
            playerIn.func_184598_c(handIn);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemstack);
    }
    
    public ItemEverlastingFood setPotionEffect(final PotionEffect effect, final float probability) {
        this.potionEffect = effect;
        this.potionProbability = probability;
        return this;
    }
    
    @SubscribeEvent
    public static void onLootTableLoad(final LootTableLoadEvent event) {
        if (!ModConfig.general.enableEverlastingFood) {
            return;
        }
        if (event.getName().toString().equals("minecraft:gameplay/fishing/fish")) {
            final LootFunction[] functions = { new GenerateEverlastingFish(new LootCondition[] { (LootCondition)new RandomChance(0.05f) }) };
            event.getTable().getPool("main").addEntry((LootEntry)new LootEntryItem(Items.field_151115_aP, 1, 0, functions, new LootCondition[0], "everlasting_fish"));
        }
        final String string = event.getName().toString();
        ResourceLocation location = null;
        switch (string) {
            case "minecraft:entities/cow":
            case "minecraft:entities/mushroom_cow": {
                location = new ResourceLocation("artifacts", "everlasting_food/beef");
                break;
            }
            case "minecraft:entities/pig": {
                location = new ResourceLocation("artifacts", "everlasting_food/porkchop");
                break;
            }
            case "minecraft:entities/chicken": {
                location = new ResourceLocation("artifacts", "everlasting_food/chicken");
                break;
            }
            case "minecraft:entities/sheep": {
                location = new ResourceLocation("artifacts", "everlasting_food/mutton");
                break;
            }
            case "minecraft:entities/rabbit": {
                location = new ResourceLocation("artifacts", "everlasting_food/rabbit");
                break;
            }
            case "minecraft:entities/spider":
            case "minecraft:entities/cave_spider": {
                location = new ResourceLocation("artifacts", "everlasting_food/spider_eye");
                break;
            }
            case "minecraft:entities/zombie":
            case "minecraft:entities/husk":
            case "minecraft:entities/zombie_villager":
            case "minecraft:entities/zombie_pigman":
            case "minecraft:entities/zombie_horse": {
                location = new ResourceLocation("artifacts", "everlasting_food/rotten_flesh");
                break;
            }
            default: {
                return;
            }
        }
        final LootEntry entry = (LootEntry)new LootEntryTable(location, 1, 0, new LootCondition[0], "entry#0");
        event.getTable().addPool(new LootPool(new LootEntry[] { entry }, new LootCondition[0], new RandomValueRange(1.0f), new RandomValueRange(0.0f), "everlasting_food"));
    }
}
