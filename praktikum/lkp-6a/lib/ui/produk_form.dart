import 'package:flutter/material.dart';

class ProdukForm extends StatefulWidget {
  const ProdukForm({super.key});

  @override
  State createState() => _ProdukFormState();
}

class _ProdukFormState extends State<ProdukForm> {
  final _kodeProdukController = TextEditingController();
  final _namaProdukController = TextEditingController();
  final _hargaProdukController = TextEditingController();

  @override
  void dispose() {
    _kodeProdukController.dispose();
    _namaProdukController.dispose();
    _hargaProdukController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Form Produk')),
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(16),
        child: Column(
          children: [
            TextField(
              decoration: const InputDecoration(labelText: 'Kode Produk'),
              controller: _kodeProdukController,
            ),
            const SizedBox(height: 12),
            TextField(
              decoration: const InputDecoration(labelText: 'Nama Produk'),
              controller: _namaProdukController,
            ),
            const SizedBox(height: 12),
            TextField(
              decoration: const InputDecoration(labelText: 'Harga'),
              keyboardType: TextInputType.number,
              controller: _hargaProdukController,
            ),
            const SizedBox(height: 20),
            ElevatedButton(
              onPressed: () {
                final kode = _kodeProdukController.text.trim();
                final nama = _namaProdukController.text.trim();
                final harga = int.tryParse(_hargaProdukController.text) ?? 0;

                Navigator.of(context).pop({
                  'kodeProduk': kode.isEmpty ? '-' : kode,
                  'namaProduk': nama.isEmpty ? 'Produk Baru' : nama,
                  'harga': harga,
                });
              },
              child: const Text('Simpan'),
            ),
          ],
        ),
      ),
    );
  }
}
