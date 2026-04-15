// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import java.util.function.Function;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import crafttweaker.mc1120.block.MCBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import crafttweaker.api.block.IBlockState;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.natives.IJavaMethod;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerBlockState implements IBracketHandler
{
    private final IJavaMethod method;
    
    public BracketHandlerBlockState() {
        this.method = CraftTweakerAPI.getJavaMethod(BracketHandlerBlockState.class, "getBlockState", String.class, String.class);
    }
    
    public static IBlockState getBlockState(final String name, final String properties) {
        IBlockState blockState = null;
        if (!ForgeRegistries.BLOCKS.containsKey(new ResourceLocation(name))) {
            CraftTweakerAPI.logError("No block found with name '" + name + "'. Air block used instead.");
        }
        final Block block = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(name));
        if (block != null) {
            blockState = new MCBlockState(block.func_176223_P());
            if (properties != null && properties.length() > 0) {
                for (final String propertyPair : properties.split(",")) {
                    final String[] splitPair = propertyPair.split("=");
                    if (splitPair.length != 2) {
                        CraftTweakerAPI.logWarning("Invalid blockstate property format '" + propertyPair + "'. Using default property value.");
                    }
                    else {
                        blockState = blockState.withProperty(splitPair[0], splitPair[1]);
                    }
                }
            }
        }
        return blockState;
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        IZenSymbol zenSymbol = null;
        final String bracketString = tokens.stream().map((Function<? super Object, ? extends String>)Token::getValue).reduce("", String::concat);
        final String[] split = bracketString.split(":", 4);
        if (split.length > 1 && "blockstate".equalsIgnoreCase(split[0])) {
            String properties = "";
            String blockName;
            if (split.length > 2) {
                blockName = split[1] + ":" + split[2];
                if (split.length > 3) {
                    properties = split[3];
                }
            }
            else {
                blockName = split[1];
            }
            if (!ForgeRegistries.BLOCKS.containsKey(new ResourceLocation(blockName))) {
                return null;
            }
            zenSymbol = new BlockStateReferenceSymbol(environment, blockName, properties);
        }
        return zenSymbol;
    }
    
    @Override
    public String getRegexMatchingString() {
        return "blockstate:.*";
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return IBlockState.class;
    }
    
    private class BlockStateReferenceSymbol implements IZenSymbol
    {
        private final IEnvironmentGlobal environment;
        private final String name;
        private final String properties;
        
        public BlockStateReferenceSymbol(final IEnvironmentGlobal environment, final String name, final String properties) {
            this.environment = environment;
            this.name = name;
            this.properties = properties;
        }
        
        @Override
        public IPartialExpression instance(final ZenPosition position) {
            return new ExpressionCallStatic(position, this.environment, BracketHandlerBlockState.this.method, new Expression[] { new ExpressionString(position, this.name), new ExpressionString(position, this.properties) });
        }
    }
}
