package de.mhaller.pd;

/**
 * The behavioral mode of a prisoner.
 *
 * <p>
 * Used by {@link PunisherPrisoner} to track whether the opponent has been
 * betrayed and permanent defection mode has been entered.
 * </p>
 *
 * @author Mike Haller
 */
enum Mode {
	/** Behaves cooperatively. */
	Cooperator,
	/** Behaves defectively. */
	Defector

}
