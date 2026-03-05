export const Colors = {
    light: {
        background: '#F8FAFC',
        text: '#0F172A',
        primary: '#2DC97E',
        secondary: '#64748B',
        progressBg: '#E2E8F0',
        progressFg: '#2DC97E',
        initializing: '#94A3B8',
        footer: '#64748B',
    },
    dark: {
        background: '#0F172A',
        text: '#FFFFFF',
        primary: '#2DC97E',
        secondary: '#2DC97E',
        progressBg: '#1E293B',
        progressFg: '#2DC97E',
        initializing: '#64748B',
        footer: '#475569',
    },
};

export type ThemeColors = typeof Colors.light;
