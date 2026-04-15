// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import java.util.HashMap;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.ExpressionInt;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import net.minecraft.item.ItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import java.util.Iterator;
import crafttweaker.mc1120.item.MCItemUtils;
import net.minecraft.util.ResourceLocation;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IngredientAny;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.symbols.IZenSymbol;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.Map;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerItem implements IBracketHandler
{
    private static final Map<String, Item> itemNames;
    private static final Map<String, Block> blockNames;
    private final IZenSymbol symbolAny;
    private final IJavaMethod method;
    
    public BracketHandlerItem() {
        this.symbolAny = CraftTweakerAPI.getJavaStaticFieldSymbol(IngredientAny.class, "INSTANCE");
        this.method = CraftTweakerAPI.getJavaMethod(BracketHandlerItem.class, "getItem", String.class, Integer.TYPE);
    }
    
    public static Map<String, Item> getItemNames() {
        return BracketHandlerItem.itemNames;
    }
    
    public static Map<String, Block> getBlockNames() {
        return BracketHandlerItem.blockNames;
    }
    
    public static void rebuildItemRegistry() {
        BracketHandlerItem.itemNames.clear();
        BracketHandlerItem.blockNames.clear();
        for (final ResourceLocation itemName : Item.field_150901_e.func_148742_b()) {
            final String domain = itemName.toString().replace(" ", "").replace("'", "");
            BracketHandlerItem.itemNames.put(domain, (Item)Item.field_150901_e.func_82594_a((Object)itemName));
        }
        for (final ResourceLocation blockName : Block.field_149771_c.func_148742_b()) {
            final String domain = blockName.toString().replace(" ", "").replace("'", "");
            BracketHandlerItem.blockNames.put(domain, (Block)Block.field_149771_c.func_82594_a((Object)blockName));
        }
        MCItemUtils.createItemList();
    }
    
    public static IItemStack getItem(final String name, final int meta) {
        final Item item = BracketHandlerItem.itemNames.get(name);
        if (item != null) {
            return CraftTweakerMC.getIItemStackWildcardSize(item, meta);
        }
        if (BracketHandlerItem.blockNames.containsKey(name)) {
            return CraftTweakerMC.getIItemStackWildcardSize(new ItemStack((Block)BracketHandlerItem.blockNames.get(name), 1, meta));
        }
        return null;
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() == 1 && tokens.get(0).getValue().equals("*")) {
            return this.symbolAny;
        }
        int fromIndex = 0;
        int toIndex = tokens.size();
        int meta = 0;
        if (tokens.size() > 2) {
            if (tokens.get(0).getValue().equals("item") && tokens.get(1).getValue().equals(":")) {
                fromIndex = 2;
            }
            if (tokens.get(tokens.size() - 1).getType() == 2 && tokens.get(tokens.size() - 2).getValue().equals(":")) {
                toIndex = tokens.size() - 2;
                meta = Integer.parseInt(tokens.get(tokens.size() - 1).getValue());
            }
            else if (tokens.get(tokens.size() - 1).getValue().equals("*") && tokens.get(tokens.size() - 2).getValue().equals(":")) {
                toIndex = tokens.size() - 2;
                meta = 32767;
            }
        }
        return this.find(environment, tokens, fromIndex, toIndex, meta);
    }
    
    private IZenSymbol find(final IEnvironmentGlobal environment, final List<Token> tokens, final int startIndex, final int endIndex, final int meta) {
        final StringBuilder valueBuilder = new StringBuilder();
        for (int i = startIndex; i < endIndex; ++i) {
            final Token token = tokens.get(i);
            valueBuilder.append(token.getValue());
        }
        final String itemName = valueBuilder.toString();
        if (BracketHandlerItem.itemNames.containsKey(itemName) || BracketHandlerItem.blockNames.containsKey(itemName)) {
            return position -> {
                new ExpressionCallStatic(position, environment, this.method, new Expression[] { new ExpressionString(position, valueBuilder.toString()), new ExpressionInt(position, meta, ZenType.INT) });
                return;
            };
        }
        return null;
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return IItemStack.class;
    }
    
    static {
        itemNames = new HashMap<String, Item>();
        blockNames = new HashMap<String, Block>();
    }
}
