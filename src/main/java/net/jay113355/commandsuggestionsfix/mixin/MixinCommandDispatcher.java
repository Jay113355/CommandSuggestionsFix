package net.jay113355.commandsuggestionsfix.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.SuggestionContext;
import net.jay113355.commandsuggestionsfix.interfaces.ISuggestionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = CommandDispatcher.class, remap = false)
public class MixinCommandDispatcher<S> {

	@Redirect(
		method = "getCompletionSuggestions(Lcom/mojang/brigadier/ParseResults;I)Ljava/util/concurrent/CompletableFuture;",
		at = @At(
			value = "INVOKE",
			target = "Lcom/mojang/brigadier/context/CommandContextBuilder;build(Ljava/lang/String;)Lcom/mojang/brigadier/context/CommandContext;"
		)
	)
	public CommandContext<S> onCompletionSuggestions(CommandContextBuilder<S> instance, String input, @Local SuggestionContext<S> nodeBeforeCursor) {
		return ((ISuggestionContext<S>) nodeBeforeCursor).commandsuggestionsfix$getContext().build(input);
	}
}
