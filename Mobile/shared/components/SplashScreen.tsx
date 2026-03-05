import React, { useEffect, useRef } from 'react';
import { View, Text, StyleSheet, Image, Animated, Dimensions, useColorScheme } from 'react-native';
import { StatusBar } from 'expo-status-bar';
import { Colors } from '../constants/Theme';

const { width } = Dimensions.get('window');

const SplashScreen = ({ onFinish }: { onFinish: () => void }) => {
    const colorScheme = useColorScheme() ?? 'dark';
    const theme = Colors[colorScheme];
    const progress = useRef(new Animated.Value(0)).current;

    useEffect(() => {
        Animated.timing(progress, {
            toValue: 1,
            duration: 7000,
            useNativeDriver: false,
        }).start(() => {
            // Small delay before finishing to show full bar
            setTimeout(onFinish, 300);
        });
    }, [onFinish, progress]);

    const progressBarWidth = progress.interpolate({
        inputRange: [0, 1],
        outputRange: ['0%', '100%'],
    });

    return (
        <View style={[styles.container, { backgroundColor: theme.background }]}>
            <StatusBar style={colorScheme === 'dark' ? 'light' : 'dark'} />

            <View style={styles.centerContent}>
                <View style={styles.logoContainer}>
                    <Image
                        source={require('../../assets/splash-icon.png')}
                        style={styles.logo}
                        resizeMode="contain"
                    />
                </View>
                <Text style={[styles.title, { color: theme.text }]}>FlowChat</Text>
                <Text style={[styles.subtitle, { color: theme.primary }]}>ACADEMIC COMMUNICATION</Text>
            </View>

            <View style={styles.bottomContent}>
                <View style={styles.progressContainer}>
                    <View style={[styles.progressBarBackground, { backgroundColor: theme.progressBg }]}>
                        <Animated.View style={[styles.progressBarForeground, { backgroundColor: theme.progressFg, width: progressBarWidth }]} />
                    </View>
                </View>
                <Text style={[styles.initializingText, { color: theme.initializing }]}>INITIALIZING</Text>

                <Text style={[styles.footerText, { color: theme.footer }]}>POWERED BY YOUR INSTITUTION</Text>
            </View>
        </View>
    );
};

const styles = StyleSheet.create({
    container: {
        flex: 1,
        alignItems: 'center',
        justifyContent: 'center',
    },
    centerContent: {
        alignItems: 'center',
        marginBottom: 100,
    },
    logoContainer: {
        shadowColor: '#10B981',
        shadowOffset: { width: 0, height: 0 },
        shadowOpacity: 0.3,
        shadowRadius: 20,
        elevation: 10,
        marginBottom: 30,
    },
    logo: {
        width: 140,
        height: 140,
        borderRadius: 32,
    },
    title: {
        fontSize: 42,
        fontWeight: '700',
        letterSpacing: 1.5,
    },
    subtitle: {
        fontSize: 13,
        letterSpacing: 3.5,
        marginTop: 10,
        fontWeight: '700',
        textTransform: 'uppercase',
    },
    bottomContent: {
        position: 'absolute',
        bottom: 60,
        width: '100%',
        alignItems: 'center',
    },
    progressContainer: {
        width: width * 0.55,
        height: 3,
        marginBottom: 20,
    },
    progressBarBackground: {
        flex: 1,
        borderRadius: 4,
        overflow: 'hidden',
    },
    progressBarForeground: {
        height: '100%',
        borderRadius: 4,
    },
    initializingText: {
        fontSize: 11,
        letterSpacing: 3,
        fontWeight: '600',
        textTransform: 'uppercase',
    },
    footerText: {
        fontSize: 10,
        letterSpacing: 1.5,
        marginTop: 50,
        fontWeight: '500',
        opacity: 0.8,
        textTransform: 'uppercase',
    },
});

export default SplashScreen;
