// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds;

import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import org.apache.logging.log4j.LogManager;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.block.ModBlocks;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import com.zeitheron.hammercore.utils.ForgeRegistryUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import vazkii.botania.api.subtile.signature.SubTileSignature;
import vazkii.botania.api.subtile.signature.BasicSignature;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import tk.zeitheron.botanicadds.compat.crafttweaker.core.ICTCompat;
import tk.zeitheron.botanicadds.compat.crafttweaker.CraftTweakerCompat;
import tk.zeitheron.botanicadds.init.LexiconBA;
import tk.zeitheron.botanicadds.init.RecipesBA;
import tk.zeitheron.botanicadds.init.ElvenTradesBA;
import tk.zeitheron.botanicadds.init.PoolRecipesBA;
import tk.zeitheron.botanicadds.init.AltarRecipesBA;
import tk.zeitheron.botanicadds.init.PetalRecipesBA;
import tk.zeitheron.botanicadds.init.GaiaPlateRecipesBA;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import tk.zeitheron.botanicadds.init.ItemsBA;
import com.zeitheron.hammercore.internal.SimpleRegistration;
import tk.zeitheron.botanicadds.init.BlocksBA;
import com.zeitheron.hammercore.utils.ReflectionUtil;
import com.zeitheron.hammercore.utils.AnnotatedInstanceUtil;
import tk.zeitheron.botanicadds.flowers.base.Flower;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.zeitheron.hammercore.HammerCore;
import net.minecraftforge.fml.common.event.FMLFingerprintViolationEvent;
import net.minecraft.creativetab.CreativeTabs;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import tk.zeitheron.botanicadds.proxy.CommonProxy;
import vazkii.botania.api.subtile.SubTileEntity;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
@Mod(modid = "botanicadds", name = "Botanic Additions", version = "12.2.6", dependencies = "required-after:hammercore@[2.0.6.14,);required-after:botania", certificateFingerprint = "9f5e2a811a8332a842b34f6967b7db0ac4f24856", updateJSON = "http://dccg.herokuapp.com/api/fmluc/310637", acceptedMinecraftVersions = "[1.12.2]")
public class BotanicAdditions
{
    public static final List<Class<? extends SubTileEntity>> flowers;
    @SidedProxy(serverSide = "tk.zeitheron.botanicadds.proxy.CommonProxy", clientSide = "tk.zeitheron.botanicadds.proxy.ClientProxy")
    public static CommonProxy proxy;
    public static final Logger LOG;
    public static final CreativeTabs TAB;
    
    @Mod.EventHandler
    public void certificateViolation(final FMLFingerprintViolationEvent e) {
        BotanicAdditions.LOG.warn("*****************************");
        BotanicAdditions.LOG.warn("WARNING: Somebody has been tampering with BotanicAdditions jar!");
        BotanicAdditions.LOG.warn("It is highly recommended that you redownload mod from https://www.curseforge.com/projects/310637 !");
        BotanicAdditions.LOG.warn("*****************************");
        HammerCore.invalidCertificates.put("botanicadds", "https://www.curseforge.com/projects/310637");
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent e) {
        ReflectionUtil.setStaticFinalField((Class)BotanicAdditions.class, "flowers", (Object)AnnotatedInstanceUtil.getTypes(e.getAsmData(), (Class)Flower.class, (Class)SubTileEntity.class));
        SimpleRegistration.registerFieldBlocksFrom((Class)BlocksBA.class, "botanicadds", BotanicAdditions.TAB);
        SimpleRegistration.registerFieldItemsFrom((Class)ItemsBA.class, "botanicadds", BotanicAdditions.TAB);
        MinecraftForge.EVENT_BUS.register((Object)BotanicAdditions.proxy);
        BotanicAdditions.proxy.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent e) {
        BotanicAdditions.proxy.init();
        GaiaPlateRecipesBA.init();
        PetalRecipesBA.init();
        AltarRecipesBA.init();
        PoolRecipesBA.init();
        ElvenTradesBA.init();
        RecipesBA.init();
        LexiconBA.init();
        final ICTCompat ictc = CraftTweakerCompat.compat();
        if (ictc != null) {
            ictc.init();
        }
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent e) {
        final ICTCompat ictc = CraftTweakerCompat.compat();
        if (ictc != null) {
            ictc.onLoadComplete();
        }
    }
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> e) {
        for (final Class<? extends SubTileEntity> cl : BotanicAdditions.flowers) {
            final Flower fl = cl.getDeclaredAnnotation(Flower.class);
            final String id = "ba_" + fl.value();
            BotaniaAPI.registerSubTile(id, (Class)cl);
            BotaniaAPI.registerSubTileSignature((Class)cl, (SubTileSignature)new BasicSignature(id));
            BotaniaAPI.addSubTileToCreativeMenu(id);
        }
    }
    
    @SubscribeEvent
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> e) {
        final ResourceLocation ultraSpreader = new ResourceLocation("botania", "spreader_3");
        ForgeRegistryUtils.deleteEntry(e.getRegistry(), ultraSpreader);
        final ModContainer c = Loader.instance().activeModContainer();
        Loader.instance().setActiveModContainer((ModContainer)Loader.instance().getIndexedModList().get("botania"));
        e.getRegistry().register(SimpleRegistration.parseShapedRecipe(new ItemStack(ModBlocks.spreader, 1, 3), new Object[] { "gsd", 'g', new ItemStack(ItemsBA.GAIA_SHARD), 's', new ItemStack(ModBlocks.spreader, 1, 2), 'd', "elvenDragonstone" }).setRegistryName(ultraSpreader));
        Loader.instance().setActiveModContainer(c);
    }
    
    static {
        flowers = null;
        LOG = LogManager.getLogger("botanicadds");
        TAB = new CreativeTabs("botanicadds") {
            public ItemStack func_78016_d() {
                return new ItemStack((Block)BlocksBA.MANA_TESSERACT);
            }
            
            public void func_78018_a(final NonNullList<ItemStack> items) {
                final Item sf = Item.func_150898_a(ModBlocks.specialFlower);
                for (final Item item : Item.field_150901_e) {
                    item.func_150895_a((CreativeTabs)this, (NonNullList)items);
                    if (item == sf) {
                        for (final Class<? extends SubTileEntity> cl : BotanicAdditions.flowers) {
                            final Flower fl = cl.getDeclaredAnnotation(Flower.class);
                            final String id = "ba_" + fl.value();
                            items.add((Object)ItemBlockSpecialFlower.ofType(id));
                        }
                    }
                }
            }
        };
    }
}
