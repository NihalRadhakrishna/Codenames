import { createContext, useState, useContext, useEffect, type ReactNode } from 'react'
import type { Session } from '../types/session'
import { getCurrentSession, createOrUpdateSession } from '../api/session'

type SessionContextType = {
    session: Session | null;
    loadingSession: boolean;
    saveSession: (displayName: string) => Promise<void>;
}

type SessionProviderProps = {
    children: ReactNode;
}

const SessionContext = createContext<SessionContextType | null>(null);

export const SessionProvider = ({ children }: SessionProviderProps) => {
    const [session, setSession] = useState<Session | null>(null);
    const [loadingSession, setLoadingSession] = useState(true);
    useEffect(() => {
        const fetchSession = async () => {
            try {
                const response = await getCurrentSession();
                setSession(response.data);
                console.info('Session fetched successfully');
            } catch (error) {
                console.error('Error fetching session:', error);
            } finally {
                setLoadingSession(false);
            }
        };
        fetchSession();
    }, []);

    const saveSession = async (displayName: string) => {
        const response = await createOrUpdateSession(displayName);
        setSession(response.data);
    }

    return (
        <SessionContext.Provider value={{ session, loadingSession, saveSession }}>
            {children}
        </SessionContext.Provider>
    );
};

export const useSession = () => {
    const context = useContext(SessionContext);
    if (!context) {
        throw new Error('useSession must be used within a SessionProvider');
    }
    return context;
}