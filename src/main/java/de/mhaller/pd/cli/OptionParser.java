package de.mhaller.pd.cli;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Small hand-rolled parser for the command line interface options.
 *
 * <p>
 * Options are given as {@code --name value} pairs (for the declared
 * option names) or as {@code --flag} (for the declared flag names);
 * every other token is kept as a positional argument. Unknown options
 * are rejected with an {@link IllegalArgumentException} so that the CLI
 * can print its usage instead of failing obscurely.
 * </p>
 *
 * @author Mike Haller
 */
final class OptionParser {

	private final Map<String, String> options = new LinkedHashMap<String, String>();

	private final Set<String> flags = new HashSet<String>();

	private final List<String> positionals = new ArrayList<String>();

	/**
	 * Parses the given arguments.
	 *
	 * @param args
	 *            the command arguments (without the command name)
	 * @param optionNames
	 *            the option names that take a value, without leading
	 *            dashes
	 * @param flagNames
	 *            the flag names, without leading dashes
	 * @return this parser, for chaining
	 * @throws IllegalArgumentException
	 *             on unknown options or unparsable values
	 */
	OptionParser parse(String[] args, String[] optionNames, String[] flagNames) {
		Set<String> options = new HashSet<String>(Arrays.asList(optionNames));
		Set<String> flags = new HashSet<String>(Arrays.asList(flagNames));
		for (int i = 0; i < args.length; i++) {
			String arg = args[i];
			if (arg.startsWith("--")) {
				String name = arg.substring(2);
				if (flags.contains(name))
					this.flags.add(name);
				else if (options.contains(name)) {
					if (i + 1 >= args.length)
						throw new IllegalArgumentException(
								"option " + arg + " requires a value");
					this.options.put(name, args[++i]);
				} else
					throw new IllegalArgumentException("unknown option: " + arg);
			} else if (arg.startsWith("-")) {
				throw new IllegalArgumentException("unknown option: " + arg
						+ " (single-dash options are only accepted before the command)");
			} else {
				positionals.add(arg);
			}
		}
		return this;
	}

	/**
	 * @param name
	 *            the option name, without leading dashes
	 * @return {@code true} if the flag was given
	 */
	boolean flag(String name) {
		return flags.contains(name);
	}

	/**
	 * @param name
	 *            the option name, without leading dashes
	 * @return the value of the option, or {@code null} if not given
	 */
	String value(String name) {
		return options.get(name);
	}

	/**
	 * @param name
	 *            the option name, without leading dashes
	 * @param fallback
	 *            the default value
	 * @return the value of the option as an int
	 * @throws IllegalArgumentException
	 *             if the value is not a parsable int
	 */
	int intValue(String name, int fallback) {
		String raw = options.get(name);
		if (raw == null)
			return fallback;
		try {
			return Integer.parseInt(raw);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException(
					"option --" + name + " expects an int: " + raw);
		}
	}

	/**
	 * @param name
	 *            the option name, without leading dashes
	 * @param fallback
	 *            the default value
	 * @return the value of the option as a long
	 * @throws IllegalArgumentException
	 *             if the value is not a parsable long
	 */
	long longValue(String name, long fallback) {
		String raw = options.get(name);
		if (raw == null)
			return fallback;
		try {
			return Long.parseLong(raw);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException(
					"option --" + name + " expects a long: " + raw);
		}
	}

	/**
	 * @param name
	 *            the option name, without leading dashes
	 * @param fallback
	 *            the default value
	 * @return the value of the option as a double
	 * @throws IllegalArgumentException
	 *             if the value is not a parsable double
	 */
	double doubleValue(String name, double fallback) {
		String raw = options.get(name);
		if (raw == null)
			return fallback;
		try {
			return Double.parseDouble(raw);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException(
					"option --" + name + " expects a number: " + raw);
		}
	}

	/**
	 * @return the positional arguments, in order
	 */
	List<String> positionals() {
		return positionals;
	}

}
